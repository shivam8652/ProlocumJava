package in.prolocum.service.lookup;

import java.util.List;

import org.springframework.stereotype.Service;

import in.prolocum.dto.lookup.DegreeGroupResponse;
import in.prolocum.dto.lookup.DegreeResponse;
import in.prolocum.dto.lookup.SpecialityResponse;
import in.prolocum.entity.lookup.Degree;
import in.prolocum.entity.lookup.DegreeGroup;
import in.prolocum.entity.lookup.Speciality;
import in.prolocum.repository.lookup.DegreeGroupRepository;
import in.prolocum.repository.lookup.DegreeRepository;
import in.prolocum.repository.lookup.SpecialityRepository;

@Service
public class DegreeGroupService {

    private final DegreeGroupRepository degreeGroupRepository;
    private final DegreeRepository degreeRepository;
    private final SpecialityRepository specialityRepository;

    public DegreeGroupService(
        DegreeGroupRepository degreeGroupRepository,
        DegreeRepository degreeRepository,
        SpecialityRepository specialityRepository
) {
    this.degreeGroupRepository = degreeGroupRepository;
    this.degreeRepository = degreeRepository;
    this.specialityRepository = specialityRepository;
}

    // Get all active degree groups
    public List<DegreeGroupResponse> getAllDegreeGroups() {

        List<DegreeGroup> degreeGroups =
                degreeGroupRepository.findByActiveTrue();

        return degreeGroups.stream()
                .map(group -> new DegreeGroupResponse(
                        group.getId(),
                        group.getName()
                ))
                .toList();
    }

    // Get degrees by degree group ID
    public List<DegreeResponse> getDegreesByGroupId(Long degreeGroupId) {

        List<Degree> degrees =
                degreeRepository.findByDegreeGroup_IdAndActiveTrue(degreeGroupId);

        return degrees.stream()
                .map(degree -> new DegreeResponse(
                        degree.getId(),
                        degree.getName(),
                        degree.getCode(),
                        degree.getRequiresSpeciality()
                ))
                .toList();
    }

    // Get specialities by degree ID

    public List<SpecialityResponse> getSpecialitiesByDegreeId(Long degreeId) {

    List<Speciality> specialities =
            specialityRepository.findByDegree_IdAndActiveTrue(degreeId);

    return specialities.stream()
            .map(speciality -> new SpecialityResponse(
                    speciality.getId(),
                    speciality.getName()
            ))
            .toList();
    }
}