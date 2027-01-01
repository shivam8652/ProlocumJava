
package in.prolocum.service.lookup;

import in.prolocum.dto.lookup.StateResponse;
import in.prolocum.entity.lookup.State;
import in.prolocum.repository.lookup.StateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StateService {

    private final StateRepository stateRepository;

    public StateService(StateRepository stateRepository) {
        this.stateRepository = stateRepository;
    }

    public List<StateResponse> getAllActiveStates() {

        return stateRepository.findByActiveTrue()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private StateResponse mapToResponse(State state) {

        return new StateResponse(
                state.getId(),
                state.getName(),
                state.getCode()
        );
    }
}
