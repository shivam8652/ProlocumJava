package in.prolocum.service.lookup;

import in.prolocum.dto.lookup.OtQualificationResponse;
import in.prolocum.entity.lookup.OtQualification;
import in.prolocum.repository.lookup.OtQualificationRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OtQualificationService {

    private final OtQualificationRepository otQualificationRepository;

    public OtQualificationService(
            OtQualificationRepository otQualificationRepository
    ) {
        this.otQualificationRepository = otQualificationRepository;
    }

    public List<OtQualificationResponse> getAllActiveQualifications() {

        List<OtQualification> qualifications =
                otQualificationRepository.findByActiveTrue();

        return qualifications.stream()
                .map(qualification -> new OtQualificationResponse(
                        qualification.getId(),
                        qualification.getName(),
                        qualification.getCode()
                ))
                .toList();
    }
}