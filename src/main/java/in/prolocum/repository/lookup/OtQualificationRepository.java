package in.prolocum.repository.lookup;

import in.prolocum.entity.lookup.OtQualification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OtQualificationRepository
        extends JpaRepository<OtQualification, Long> {

    List<OtQualification> findByActiveTrue();
}