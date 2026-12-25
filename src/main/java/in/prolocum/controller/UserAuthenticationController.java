package in.prolocum.controller;

import java.security.SecureRandom;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.prolocum.dto.ApiResponse;
import in.prolocum.dto.UserDto;
import in.prolocum.redis.RedisService;
import in.prolocum.service.UserAuthService;

@Controller
@RequestMapping("/user")
public class UserAuthenticationController {

    private final RedisService redisService;
    private final UserAuthService userAuthService;
    private final SecureRandom secureRandom = new SecureRandom();

    UserAuthenticationController(RedisService redisService,UserAuthService userAuthService){

        this.redisService = redisService;
        this.userAuthService = userAuthService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> signup(@RequestBody UserDto user){

        return null;

    }

    @GetMapping("/signup-otp")
    public ResponseEntity<ApiResponse> signUpOtp(@RequestParam(value = "mobileNo",required = true) String mobileNo){

        String otp = generateNumericOtp(6);

        int statusCode = userAuthService.sendOtpForSignup(mobileNo,otp);

        if(statusCode == 3001){

            redisService.save(mobileNo,otp,6000);
            return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.toString(),"OTP Send Successsfully!",null));

        }else{

            return ResponseEntity.internalServerError().body(new ApiResponse(HttpStatus.INTERNAL_SERVER_ERROR.toString(),"Failed to Send OTP!",null));
        }

    }

    @GetMapping(value = "/verify-signup-otp")
    public ResponseEntity<ApiResponse> verifySignUpOtp(@RequestParam(value = "mobileNo",required = true) String mobileNo,@RequestParam(value = "otp",required = true) String otp){

        Object otpToVerify = redisService.get(mobileNo);

        if(otpToVerify==null){

            return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.toString(),"OTP Expired!",null));

        }else if(otpToVerify.toString().equals(otp)){

            return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.toString(),"OTP Verified!",null));

        }else{

            return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.toString(),"Wrong OTP!",null));
        }

    }

    private String generateNumericOtp(int length) {

        StringBuilder otp = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            otp.append(secureRandom.nextInt(10)); // 0-9
        }
        return otp.toString();
    }
}
