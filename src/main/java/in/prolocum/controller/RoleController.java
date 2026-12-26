package in.prolocum.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.prolocum.dto.lookup.RoleResponse;
import in.prolocum.service.lookup.RoleService;

@RestController
@RequestMapping("/api/lookups/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping(version = "1.0")
    public List<RoleResponse> getAllActiveRoles() {
        return roleService.getAllActiveRoles();
    }
}