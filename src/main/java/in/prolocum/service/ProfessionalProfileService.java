package in.prolocum.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import in.prolocum.dto.ProfessionalProfileResponse;
import in.prolocum.dto.ProfessionalProfileResponse.LookupName;
import in.prolocum.dto.ProfessionalProfileResponse.LookupCode;
import in.prolocum.dto.ProfessionalProfileResponse.DegreeInfo;

import in.prolocum.entity.ProfessionalProfile;
import in.prolocum.entity.lookup.Degree;
import in.prolocum.entity.lookup.DegreeGroup;
import in.prolocum.entity.lookup.Speciality;
import in.prolocum.entity.lookup.State;

import in.prolocum.repository.ProfessionalProfileRepository;

@Service
public class ProfessionalProfileService {

    private final ProfessionalProfileRepository profileRepository;

    public ProfessionalProfileService(
            ProfessionalProfileRepository profileRepository) {

        this.profileRepository = profileRepository;
    }

    @Transactional(readOnly = true)
    public ProfessionalProfileResponse getProfile(Long userId) {

        // Fetch professional profile
        ProfessionalProfile profile = profileRepository
                .findByUser_Id(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Professional profile not found"
                ));

        // Retrieve lookup entities
        Degree degree = profile.getDegree();

        DegreeGroup group = degree.getDegreeGroup();

        Speciality speciality = profile.getSpeciality();

        State state = profile.getState();

        // Map degree group
        LookupName degreeGroupResponse = new LookupName(
                group.getId(),
                group.getName()
        );

        // Map degree
        DegreeInfo degreeResponse = new DegreeInfo(
                degree.getId(),
                degree.getName(),
                degree.getCode(),
                degree.getRequiresSpeciality()
        );

        // Map speciality if present
        LookupName specialityResponse = null;

        if (speciality != null) {

            specialityResponse = new LookupName(
                    speciality.getId(),
                    speciality.getName()
            );
        }

        // Map state
        LookupCode stateResponse = new LookupCode(
                state.getId(),
                state.getName(),
                state.getCode()
        );

        // Build final response
        return new ProfessionalProfileResponse(
                profile.getUser().getId(),
                profile.getId(),

                "PROFESSIONAL",
                profile.getSalutation(),
                profile.getFirstName(),
                profile.getLastName(),
                profile.getName(),

                profile.getAge(),
                profile.getSex(),
                profile.getExperienceYears(),

                degreeGroupResponse,
                degreeResponse,
                specialityResponse,

                profile.getRegistrationNumber(),

                stateResponse,

                profile.getAddress(),
                profile.getCity(),
                profile.getMobileNumber(),
                profile.getEmail(),
                profile.getUpiId()
        );
    }
}
