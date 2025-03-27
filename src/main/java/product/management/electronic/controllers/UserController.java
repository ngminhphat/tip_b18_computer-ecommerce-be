
package product.management.electronic.controllers;

import jakarta.mail.MessagingException;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.AuthDto;
import product.management.electronic.dto.ResetPasswordDto;
import product.management.electronic.exceptions.ConflictException;


import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import product.management.electronic.dto.UserDto;
import org.springframework.security.access.prepost.PreAuthorize;
import product.management.electronic.entities.User;
import product.management.electronic.response.ApiResponse;
import product.management.electronic.services.UserService;

import java.util.*;
import java.io.IOException;
import java.util.stream.Collectors;


@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @PostMapping("/forgotPassword")
    public ResponseEntity<String> forgotPassword(@RequestParam String email) {
        try {
            String response = userService.forgotPassword(email);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            throw  new ConflictException("EMAIL IS DON'T EXISTS");
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/resetPassword")
    public ResponseEntity<ApiResponse> changePassword(@RequestBody ResetPasswordDto request) {
        AuthDto passwordDto = userService.changePassword(request.getUsername(), request.getOldPassword(), request.getNewPassword());
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), passwordDto));
    }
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

}