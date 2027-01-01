package in.prolocum.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.prolocum.dto.lookup.OtSkillResponse;
import in.prolocum.service.lookup.OtSkillService;

@RestController
@RequestMapping("/api/lookups/ot-skills")
public class OtSkillController {

    private final OtSkillService otSkillService;

    public OtSkillController(OtSkillService otSkillService) {
        this.otSkillService = otSkillService;
    }

    @GetMapping(version = "1.0")
    public List<OtSkillResponse> getAllActiveSkills() {
        return otSkillService.getAllActiveSkills();
    }
}