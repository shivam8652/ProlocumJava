package in.prolocum.service;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import in.prolocum.dto.ProfessionalRegistrationRequest;
import in.prolocum.entity.ProfessionalProfile;
import in.prolocum.entity.User;
import in.prolocum.entity.lookup.Degree;
import in.prolocum.entity.lookup.Speciality;
import in.prolocum.entity.lookup.State;
import in.prolocum.repository.ProfessionalProfileRepository;
import in.prolocum.repository.UserRepository;
import in.prolocum.repository.lookup.DegreeRepository;
import in.prolocum.repository.lookup.SpecialityRepository;
import in.prolocum.repository.lookup.StateRepository;

@Service
public class ProfessionalRegistrationService {

    private final UserRepository userRepository;
    private final ProfessionalProfileRepository profileRepository;
    private final DegreeRepository degreeRepository;
    private final SpecialityRepository specialityRepository;
    private final StateRepository stateRepository;
    private final SignupVerificationService verificationService;

    public ProfessionalRegistrationService(
            UserRepository userRepository,
            ProfessionalProfileRepository profileRepository,
            DegreeRepository degreeRepository,
            SpecialityRepository specialityRepository,
            StateRepository stateRepository,
            SignupVerificationService verificationService) {

        this.userRepository = userRepository;
        this.profileRepository = profileRepository;
        this.degreeRepository = degreeRepository;
        this.specialityRepository = specialityRepository;
        this.stateRepository = stateRepository;
        this.verificationService = verificationService;
    }

    @Transactional
    public Map<String, Object> register(
            ProfessionalRegistrationRequest request) {

        // 1. Check duplicate mobile number
        if (userRepository.existsByUsername(request.mobileNumber())
                || profileRepository.existsByMobileNumber(
                        request.mobileNumber())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Mobile number already registered"
            );
        }

        // 2. Check duplicate email
        if (profileRepository.existsByEmail(request.email())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email already registered"
            );
        }

        // 3. Validate degree
        Degree degree = degreeRepository
                .findById(request.degreeId())
                .filter(d -> Boolean.TRUE.equals(d.getActive()))
                .filter(d -> Boolean.TRUE.equals(
                        d.getDegreeGroup().getActive()))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid degree"
                ));

        // OT-specific registration will be implemented separately
        if ("OT_TECHNICIAN".equals(degree.getCode())) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_IMPLEMENTED,
                    "OT technician registration is not implemented yet"
            );
        }

        // 4. Validate speciality
        Speciality speciality = null;

        if (Boolean.TRUE.equals(degree.getRequiresSpeciality())
                && request.specialityId() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Speciality is required for this degree"
            );
        }

        if (request.specialityId() != null) {

            if (!Boolean.TRUE.equals(degree.getRequiresSpeciality())) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Speciality is not required for this degree"
                );
            }

            speciality = specialityRepository
                    .findById(request.specialityId())
                    .filter(s -> Boolean.TRUE.equals(s.getActive()))
                    .filter(s -> s.getDegree().getId().equals(
                            degree.getId()))
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Invalid speciality for selected degree"
                    ));
        }

        // 5. Validate state
        State state = stateRepository
                .findById(request.stateId())
                .filter(s -> Boolean.TRUE.equals(s.getActive()))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid state"
                ));

        // 6. Validate legacy full-name column length
        String fullName = request.salutation() + " "
                + request.firstName() + " "
                + request.lastName();

        if (fullName.length() > 150) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Full name cannot exceed 150 characters"
            );
        }

        // 7. Verify and consume registration token
        boolean verified = verificationService
                .consumeRegistrationToken(
                        request.mobileNumber(),
                        request.registrationToken()
                );

        if (!verified) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid or expired registration token"
            );
        }

        // 8. Create and save user
        User user = User.otpAccount(request.mobileNumber());

        User savedUser = userRepository.save(user);

        // 9. Create professional profile
        ProfessionalProfile profile = new ProfessionalProfile(
                savedUser,
                request.salutation(),
                request.firstName(),
                request.lastName(),
                request.age(),
                request.sex(),
                request.experienceYears(),
                degree,
                speciality,
                request.registrationNumber(),
                state,
                request.address(),
                request.city(),
                request.mobileNumber(),
                request.email(),
                request.upiId()
        );

        ProfessionalProfile savedProfile =
                profileRepository.save(profile);

        // 10. Return registration result
        return Map.of(
                "userId", savedUser.getId(),
                "profileId", savedProfile.getId(),
                "name", savedProfile.getName()
        );
    }
}