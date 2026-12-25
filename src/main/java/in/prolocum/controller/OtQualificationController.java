package in.prolocum.controller;

import in.prolocum.dto.lookup.OtQualificationResponse;
import in.prolocum.service.lookup.OtQualificationService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lookups/ot-qualifications")
public class OtQualificationController {

    private final OtQualificationService otQualificationService;

    public OtQualificationController(
            OtQualificationService otQualificationService
    ) {
        this.otQualificationService = otQualificationService;
    }

    @GetMapping
    public List<OtQualificationResponse> getAllActiveQualifications() {
        return otQualificationService.getAllActiveQualifications();
    }
}