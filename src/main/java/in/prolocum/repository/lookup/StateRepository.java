package in.prolocum.repository.lookup;

import in.prolocum.entity.lookup.State;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StateRepository extends JpaRepository<State, Long> {

    List<State> findByActiveTrue();
}
