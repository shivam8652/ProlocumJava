package in.prolocum.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.prolocum.dto.lookup.DegreeGroupResponse;
import in.prolocum.dto.lookup.DegreeResponse;
import in.prolocum.dto.lookup.SpecialityResponse;
import in.prolocum.service.lookup.DegreeGroupService;

@RestController
@RequestMapping("/api/lookups")
public class LookupController {

    private final DegreeGroupService degreeGroupService;

    public LookupController(DegreeGroupService degreeGroupService) {
        this.degreeGroupService = degreeGroupService;
    }

    // Get all degree groups
    @GetMapping(value = "/degree-groups", version = "1.0")
    public List<DegreeGroupResponse> getAllDegreeGroups() {
        return degreeGroupService.getAllDegreeGroups();
    }

    // Get degrees by degree group ID
    @GetMapping(value = "/degree-groups/{degreeGroupId}/degrees", version = "1.0")
    public List<DegreeResponse> getDegreesByGroupId(
            @PathVariable Long degreeGroupId
    ) {
        return degreeGroupService.getDegreesByGroupId(degreeGroupId);
    }

    // Get specialities by degree ID
    @GetMapping(value = "/degrees/{degreeId}/specialities", version = "1.0")
    public List<SpecialityResponse> getSpecialitiesByDegreeId(
            @PathVariable Long degreeId
    ) {
        return degreeGroupService.getSpecialitiesByDegreeId(degreeId);
    }
}