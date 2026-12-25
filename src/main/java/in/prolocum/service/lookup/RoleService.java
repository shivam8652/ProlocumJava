package in.prolocum.service.lookup;

import in.prolocum.dto.lookup.RoleResponse;
import in.prolocum.entity.lookup.Role;
import in.prolocum.repository.lookup.RoleRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public List<RoleResponse> getAllActiveRoles() {

        List<Role> roles = roleRepository.findByActiveTrue();

        return roles.stream()
                .map(role -> new RoleResponse(
                        role.getId(),
                        role.getName(),
                        role.getCode()
                ))
                .toList();
    }
}