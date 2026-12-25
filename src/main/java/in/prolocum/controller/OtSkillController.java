package in.prolocum.controller;

import in.prolocum.dto.lookup.OtSkillResponse;
import in.prolocum.service.lookup.OtSkillService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lookups/ot-skills")
public class OtSkillController {

    private final OtSkillService otSkillService;

    public OtSkillController(OtSkillService otSkillService) {
        this.otSkillService = otSkillService;
    }

    @GetMapping
    public List<OtSkillResponse> getAllActiveSkills() {
        return otSkillService.getAllActiveSkills();
    }
}