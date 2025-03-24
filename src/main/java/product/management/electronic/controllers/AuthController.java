package product.management.electronic.controllers;
import product.management.electronic.exceptions.UnauthorizedException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.LoginDto;
import product.management.electronic.dto.AuthenticationDto;
import product.management.electronic.dto.TokenDto;
import product.management.electronic.services.AuthService;
import product.management.electronic.services.JwtTokenService;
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
    public ResponseEntity<ApiResponse> login(@RequestBody AuthenticationDto authenticationDto) {
        LoginDto loginResponse = authService.login(authenticationDto);
        return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Login successful", loginResponse));
    }
    @Operation(summary = "Refresh token")
    @PostMapping("/refreshToken")
    public ResponseEntity<ApiResponse> refreshToken(@RequestHeader(value = "Authorization", required = false) String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new UnauthorizedException("Authorization header missing or invalid");
        }
        try {
            String refreshToken = authorizationHeader.replace("Bearer ", "");
            String token = jwtTokenService.createRefreshToken(refreshToken);
            return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), new TokenDto(token)));
        } catch (UnauthorizedException e) {
            throw e;
        }
    }

    @SecurityRequirement(name = "JWT")
    @Operation(summary = "Log out")
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse> logout(@RequestHeader(value = "Authorization", required = false) String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            throw new UnauthorizedException("Authorization header missing or invalid");
        }
        try {
            authService.logout(authorizationHeader.replace("Bearer ", ""));
            return ResponseEntity.ok(new ApiResponse(HttpStatus.OK.value(), "Logout successful", null));
        } catch (UnauthorizedException e) {
            return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                    .body(new ApiResponse(HttpStatus.NOT_IMPLEMENTED.value(), "NOT_IMPLEMENTED", null));
        }
    }





}
