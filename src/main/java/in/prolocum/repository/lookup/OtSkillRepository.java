package in.prolocum.repository.lookup;

import in.prolocum.entity.lookup.OtSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OtSkillRepository extends JpaRepository<OtSkill, Long> {

    List<OtSkill> findByActiveTrue();
}