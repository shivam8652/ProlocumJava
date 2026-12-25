package in.prolocum.controller;

import in.prolocum.dto.lookup.RoleResponse;
import in.prolocum.service.lookup.RoleService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lookups/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    public List<RoleResponse> getAllActiveRoles() {
        return roleService.getAllActiveRoles();
    }
}