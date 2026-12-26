package in.prolocum.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.prolocum.dto.lookup.StateResponse;
import in.prolocum.service.lookup.StateService;

@RestController
@RequestMapping("/api/lookups/states")
public class StateController {

    private final StateService stateService;

    public StateController(StateService stateService) {
        this.stateService = stateService;
    }

    @GetMapping(version = "1.0")
    public List<StateResponse> getAllStates() {
        return stateService.getAllActiveStates();
    }
}
