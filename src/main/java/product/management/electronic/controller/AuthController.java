package product.management.electronic.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.Dto.LoginResponseDto;
import product.management.electronic.Dto.AuthenticationDto;
import product.management.electronic.Dto.TokenDto;
import product.management.electronic.service.AuthService;
import product.management.electronic.service.JwtTokenService;
import product.management.electronic.exceptions.ForbiddenException;
import product.management.electronic.response.ApiResponse;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;
    private final JwtTokenService jwtTokenService;

    public AuthController(AuthService authService, JwtTokenService jwtTokenService) {
        this.authService = authService;
        this.jwtTokenService = jwtTokenService;
    }
    @Operation(summary = "Login")
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody AuthenticationDto authenticationDto) {
        LoginResponseDto loginResponse = authService.login(authenticationDto);
        return ResponseEntity.ok(loginResponse);
    }
    @Operation(summary = "Refresh token")
    @PostMapping("/refreshToken")
    public ResponseEntity<ApiResponse> refreshToken(@RequestHeader("Authorization") String authorizationHeader) throws ForbiddenException {
        String refreshToken = authorizationHeader.replace("Bearer ", "");
        String token = jwtTokenService.createRefreshToken(refreshToken);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), new TokenDto(token)));
    }
    @Operation(summary = "Log out")
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse> logout(@RequestHeader("Authorization") String authorizationHeader) {
        String token = authorizationHeader.replace("Bearer ", "");
        authService.logout(token);
        ApiResponse response = new ApiResponse(HttpStatus.OK.value());
        response.setMessage("Logout successful");
        return ResponseEntity.ok(response);
    }
}
