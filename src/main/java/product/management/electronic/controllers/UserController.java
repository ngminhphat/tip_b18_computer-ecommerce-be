package product.management.electronic.controllers;

import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.AuthDto;
import product.management.electronic.dto.ResetPasswordDto;
import product.management.electronic.response.ApiResponse;
import product.management.electronic.services.UserService;

import java.io.IOException;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    @PostMapping("/forgotPassword")
    public ResponseEntity<ApiResponse> forgotPassword(@RequestParam String email) throws MessagingException, IOException {
        userService.forgotPassword(email);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Check your email"));
    }
    @PreAuthorize("isAuthenticated()")
    @PutMapping("/changePassword")
    public ResponseEntity<ApiResponse> changePassword(@RequestBody ResetPasswordDto request) {
        AuthDto passwordDto = userService.changePassword(request.getUsername(), request.getOldPassword(), request.getNewPassword());
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), passwordDto));
    }
}
