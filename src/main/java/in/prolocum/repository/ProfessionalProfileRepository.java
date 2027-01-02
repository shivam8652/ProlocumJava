package in.prolocum.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.prolocum.entity.ProfessionalProfile;

public interface ProfessionalProfileRepository
        extends JpaRepository<ProfessionalProfile, Long> {

    boolean existsByMobileNumber(String mobileNumber);

    boolean existsByEmail(String email);

    Optional<ProfessionalProfile> findByUser_Id(Long userId);
}