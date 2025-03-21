package product.management.electronic.mapper;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import product.management.electronic.Dto.SignupRequest;
import product.management.electronic.Repository.RoleRepository;
import product.management.electronic.entity.Role;
import product.management.electronic.entity.RoleType;
import product.management.electronic.entity.user;

import java.util.HashSet;
import java.util.Set;

@Component
public class UserMapper {
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public UserMapper(PasswordEncoder passwordEncoder, RoleRepository roleRepository) {
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    public user toEntity(SignupRequest request) {
        user user = new user();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Xử lý phân quyền
        Set<Role> roles = new HashSet<>();
        if (request.getRoles() == null || request.getRoles().isEmpty()) {
            roles.add(roleRepository.findByName(RoleType.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException("Default role not found")));
        } else {
            request.getRoles().forEach(role -> {
                RoleType roleType = RoleType.valueOf(role.toUpperCase());
                Role foundRole = roleRepository.findByName(roleType)
                        .orElseThrow(() -> new RuntimeException("Role not found: " + role));
                roles.add(foundRole);
            });
        }
        user.setRole(roles);
        return user;
    }
}