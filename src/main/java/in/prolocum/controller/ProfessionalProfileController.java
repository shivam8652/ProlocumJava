package in.prolocum.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.prolocum.dto.ApiResponse;
import in.prolocum.dto.ProfessionalProfileResponse;
import in.prolocum.service.ProfessionalProfileService;
import in.prolocum.service.ProfileAccessService;

@RestController
@RequestMapping("/user")
public class ProfessionalProfileController {

    private final ProfessionalProfileService profileService;

    private final ProfileAccessService profileAccessService;

    public ProfessionalProfileController(
            ProfessionalProfileService profileService,
            ProfileAccessService profileAccessService) {

        this.profileService = profileService;
        this.profileAccessService = profileAccessService;
    }

    @GetMapping(value = "/profile", version = "1.0")
    public ResponseEntity<ApiResponse> getProfile(
            @RequestHeader(
                    value = "Authorization",
                    required = false
            ) String authorization) {

        // Validate Authorization header
        if (authorization == null
                || !authorization.regionMatches(
                        true, 0, "Bearer ", 0, 7)) {

            return unauthorized();
        }

        // Extract access token
        String token = authorization.substring(7).trim();

        // Validate token and retrieve authenticated user ID
        Long userId = profileAccessService.getUserId(token);

        if (userId == null) {
            return unauthorized();
        }

        // Get professional profile
        ProfessionalProfileResponse profile =
                profileService.getProfile(userId);

        return ResponseEntity.ok()
                .header("Cache-Control", "no-store")
                .body(new ApiResponse(
                        "200 OK",
                        "Profile Retrieved Successfully!",
                        profile
                ));
    }

    private ResponseEntity<ApiResponse> unauthorized() {

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .header("WWW-Authenticate", "Bearer")
                .header("Cache-Control", "no-store")
                .body(new ApiResponse(
                        "401 UNAUTHORIZED",
                        "Missing, invalid or expired access token",
                        null
                ));
    }
}