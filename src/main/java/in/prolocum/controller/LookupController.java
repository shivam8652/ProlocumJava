package in.prolocum.controller;

import in.prolocum.dto.lookup.DegreeGroupResponse;
import in.prolocum.dto.lookup.DegreeResponse;
import in.prolocum.service.lookup.DegreeGroupService;
import in.prolocum.dto.lookup.SpecialityResponse;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lookups")
public class LookupController {

    private final DegreeGroupService degreeGroupService;

    public LookupController(DegreeGroupService degreeGroupService) {
        this.degreeGroupService = degreeGroupService;
    }

    // Get all degree groups
    @GetMapping("/degree-groups")
    public List<DegreeGroupResponse> getAllDegreeGroups() {
        return degreeGroupService.getAllDegreeGroups();
    }

    // Get degrees by degree group ID
    @GetMapping("/degree-groups/{degreeGroupId}/degrees")
    public List<DegreeResponse> getDegreesByGroupId(
            @PathVariable Long degreeGroupId
    ) {
        return degreeGroupService.getDegreesByGroupId(degreeGroupId);
    }

    // Get specialities by degree ID
    @GetMapping("/degrees/{degreeId}/specialities")
    public List<SpecialityResponse> getSpecialitiesByDegreeId(
            @PathVariable Long degreeId
    ) {
        return degreeGroupService.getSpecialitiesByDegreeId(degreeId);
    }
}