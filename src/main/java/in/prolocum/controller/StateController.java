package in.prolocum.controller;

import in.prolocum.dto.lookup.StateResponse;
import in.prolocum.service.lookup.StateService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lookups/states")
public class StateController {

    private final StateService stateService;

    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    @GetMapping
    public List<StateResponse> getAllStates() {
        return stateService.getAllActiveStates();
    }
}
