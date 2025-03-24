package product.management.electronic.mapper;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import product.management.electronic.Dto.RegisterDto;
import product.management.electronic.Repository.RoleRepository;
import product.management.electronic.entity.Role;
import product.management.electronic.Enums.RoleType;
import product.management.electronic.entity.User;
import product.management.electronic.Enums.RoleType;
import product.management.electronic.exceptions.ResourceNotFoundException;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class UserMapper {
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public UserMapper(PasswordEncoder passwordEncoder, RoleRepository roleRepository) {
        this.passwordEncoder = passwordEncoder;
        this.roleRepository = roleRepository;
    }

    public User toEntity(RegisterDto request) {
        User user = new User();
        user.setFullname(request.getFullname());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        // Xử lý phân quyền
        Set<Role> roles = new HashSet<>();
        if (request.getRoles() == null || request.getRoles().isEmpty() || request.getRoles().contains("string")) {
            roles.add(roleRepository.findByName(RoleType.ROLE_USER)
                    .orElseThrow(() -> new ResourceNotFoundException("Default role not found")));
        } else {
            Set<String> validRoles = Arrays.stream(RoleType.values())
                    .map(Enum::name)
                    .collect(Collectors.toSet());

            for (String role : request.getRoles()) {
                if (!validRoles.contains(role.toUpperCase())) {
                    throw new ResourceNotFoundException("Role not found: " + role);
                }

                RoleType roleType = RoleType.valueOf(role.toUpperCase());
                Role foundRole = roleRepository.findByName(roleType)
                        .orElseThrow(() -> new ResourceNotFoundException("Role not found: " + role));
                roles.add(foundRole);
            }
        }
        user.setRole(roles);
        return user;
    }
}
