package in.prolocum.service.lookup;

import in.prolocum.dto.lookup.OtSkillResponse;
import in.prolocum.entity.lookup.OtSkill;
import in.prolocum.repository.lookup.OtSkillRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OtSkillService {

    private final OtSkillRepository otSkillRepository;

    public OtSkillService(OtSkillRepository otSkillRepository) {
        this.otSkillRepository = otSkillRepository;
    }

    public List<OtSkillResponse> getAllActiveSkills() {

        List<OtSkill> skills = otSkillRepository.findByActiveTrue();

        return skills.stream()
                .map(skill -> new OtSkillResponse(
                        skill.getId(),
                        skill.getName(),
                        skill.getCode()
                ))
                .toList();
    }
}