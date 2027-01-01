package in.prolocum.repository.lookup;

import in.prolocum.entity.lookup.Speciality;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpecialityRepository extends JpaRepository<Speciality, Long> {

    List<Speciality> findByDegree_IdAndActiveTrue(Long degreeId);

}