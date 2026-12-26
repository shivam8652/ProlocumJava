package in.prolocum.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.prolocum.dto.lookup.OtQualificationResponse;
import in.prolocum.service.lookup.OtQualificationService;

@RestController
@RequestMapping("/api/lookups/ot-qualifications")
public class OtQualificationController {

    private final OtQualificationService otQualificationService;

    public OtQualificationController(
            OtQualificationService otQualificationService
    ) {
        this.otQualificationService = otQualificationService;
    }

    @GetMapping(version = "1.0")
    public List<OtQualificationResponse> getAllActiveQualifications() {
        return otQualificationService.getAllActiveQualifications();
    }
}