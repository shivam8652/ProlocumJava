package in.prolocum.controller;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.prolocum.dto.ApiResponse;
import in.prolocum.dto.ProfessionalRegistrationRequest;
import in.prolocum.service.ProfessionalRegistrationService;
import in.prolocum.service.ProfileAccessService;
import in.prolocum.service.SignupVerificationService;
import in.prolocum.service.UserAuthService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/user")
public class UserAuthenticationController {

    private final UserAuthService userAuthService;

    private final SignupVerificationService verificationService;

    private final ProfessionalRegistrationService registrationService;

    private final ProfileAccessService profileAccessService;

    private final SecureRandom secureRandom = new SecureRandom();

    public UserAuthenticationController(
            UserAuthService userAuthService,
            SignupVerificationService verificationService,
            ProfessionalRegistrationService registrationService,
            ProfileAccessService profileAccessService) {

        this.userAuthService = userAuthService;
        this.verificationService = verificationService;
        this.registrationService = registrationService;
        this.profileAccessService = profileAccessService;
    }

    // Register professional
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> signup(
            @Valid @RequestBody ProfessionalRegistrationRequest request) {

        Map<String, Object> data = new HashMap<>(
                registrationService.register(request)
        );

        Long userId = ((Number) data.get("userId")).longValue();

        // Generate access token
        String accessToken =
                profileAccessService.generateAccessToken(userId);

        data.put("accessToken", accessToken);
        data.put("tokenType", "Bearer");
        data.put("expiresIn", 1800);

        return ResponseEntity.status(HttpStatus.CREATED)
                .header("Cache-Control", "no-store")
                .body(new ApiResponse(
                        HttpStatus.CREATED.toString(),
                        "Registration Successful!",
                        data
                ));
    }

    // Send signup OTP
    @GetMapping("/signup-otp")
    public ResponseEntity<ApiResponse> signUpOtp(
            @RequestParam("mobileNo") String mobileNo) {

        if (!mobileNo.matches("[0-9]{10}")) {

            return ResponseEntity.badRequest().body(
                    new ApiResponse(
                            "400 BAD_REQUEST",
                            "Invalid mobile number",
                            null
                    )
            );
        }

        String otp = generateNumericOtp(6);

        Integer statusCode =
                userAuthService.sendOtpForSignup(mobileNo, otp);

        if (Integer.valueOf(3001).equals(statusCode)) {

            verificationService.saveOtp(mobileNo, otp);

            return ResponseEntity.ok(
                    new ApiResponse(
                            HttpStatus.OK.toString(),
                            "OTP Send Successsfully!",
                            null
                    )
            );
        }

        return ResponseEntity.internalServerError().body(
                new ApiResponse(
                        HttpStatus.INTERNAL_SERVER_ERROR.toString(),
                        "Failed to Send OTP!",
                        null
                )
        );
    }

    // Verify signup OTP
    @GetMapping("/verify-signup-otp")
    public ResponseEntity<ApiResponse> verifySignUpOtp(
            @RequestParam("mobileNo") String mobileNo,
            @RequestParam("otp") String otp) {

        if (!mobileNo.matches("[0-9]{10}")
                || !otp.matches("[0-9]{6}")) {

            return ResponseEntity.badRequest().body(
                    new ApiResponse(
                            "400 BAD_REQUEST",
                            "Invalid mobile number or OTP",
                            null
                    )
            );
        }

        var result = verificationService.verifyOtp(mobileNo, otp);

        if ("VERIFIED".equals(result.status())) {

            return ResponseEntity.ok(
                    new ApiResponse(
                            "200 OK",
                            "OTP Verified!",
                            Map.of(
                                    "registrationToken",
                                    result.registrationToken(),
                                    "expiresIn", 600
                            )
                    )
            );
        }

        if ("WRONG".equals(result.status())) {

            return ResponseEntity.ok(
                    new ApiResponse(
                            "200 OK",
                            "Wrong OTP!",
                            null
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse(
                        "200 OK",
                        "OTP Expired!",
                        null
                )
        );
    }

    // Generate numeric OTP
    private String generateNumericOtp(int length) {

        StringBuilder otp = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            otp.append(secureRandom.nextInt(10));
        }

        return otp.toString();
    }
}