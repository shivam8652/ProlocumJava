package in.prolocum.repository.lookup;

import in.prolocum.entity.lookup.DegreeGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DegreeGroupRepository
        extends JpaRepository<DegreeGroup, Long> {

    List<DegreeGroup> findByActiveTrue();
}