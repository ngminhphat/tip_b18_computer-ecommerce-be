package product.management.electronic.controllers;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PathVariable;
import product.management.electronic.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import product.management.electronic.entities.User;
import product.management.electronic.response.ApiResponse;
import product.management.electronic.services.UserService;

import java.util.*;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @Operation(summary = "Get all user")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/getAllUsers")
    public ResponseEntity<ApiResponse> userList() {
        List<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), users));
    }

    @Operation(summary = "Get user by id")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/get/{userId}")
    public ResponseEntity<ApiResponse> getUser(@PathVariable String userId) {
        UserDto userDto = userService.getUserById(userId);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), userDto));
    }

    @Operation(summary = "Get current user")
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/me")
    public ResponseEntity<ApiResponse> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username);
        UserDto userDto = new UserDto(
                user.getId().toString(),
                user.getUsername(),
                user.getFullname(),
                user.getEmail(),
                user.getPassword(),
                user.getPhone(),
                user.getAddress(),
                user.getRole().stream().map(role -> role.getName().name()).collect(Collectors.toSet()),
                user.getCreateAt()
        );
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), userDto));
    }
}