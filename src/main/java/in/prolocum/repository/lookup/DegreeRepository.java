package in.prolocum.repository.lookup;

import in.prolocum.entity.lookup.Degree;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DegreeRepository extends JpaRepository<Degree, Long> {

    List<Degree> findByDegreeGroup_IdAndActiveTrue(Long degreeGroupId);

}