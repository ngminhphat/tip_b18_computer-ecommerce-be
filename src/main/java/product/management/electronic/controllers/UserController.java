package product.management.electronic.controllers;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.AuthDto;
import product.management.electronic.dto.ResetPasswordDto;
import product.management.electronic.exceptions.ConflictException;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.UpdateUserDto;
import product.management.electronic.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import product.management.electronic.response.ApiResponse;
import product.management.electronic.services.UserService;
import java.util.*;

import java.io.IOException;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @Operation(summary = "Get all user")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/getAllUsers")
    public ResponseEntity<ApiResponse> getAllUsers() {
        List<UserDto> users = userService.getAllUsers();
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), users));
    }
    @Operation(summary = "Get current user")
    @PreAuthorize("isAuthenticated()")
    @GetMapping("/me")
    public ResponseEntity<ApiResponse> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        UserDto userDto = userService.findByUsername(username);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), userDto));
    }

    @Operation(summary = "Get user by id")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @GetMapping("/getById/{userId}")
    public ResponseEntity<ApiResponse> getUser(@PathVariable("userId") String userId) {
        UserDto userDto = userService.getUserById(userId);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), userDto));
    }

    @Operation(summary = "Update user information by ID")
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/update/{userId}")
    public ResponseEntity<ApiResponse> updateUserById(@PathVariable("userId") String userId,
                                                      @Valid @RequestBody UpdateUserDto request) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String currentUsername = authentication.getName();
        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));

        UserDto updatedUser = userService.updateUserById(userId, request, currentUsername, isAdmin);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), updatedUser));
    }

}