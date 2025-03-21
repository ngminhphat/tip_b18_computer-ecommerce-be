package product.management.electronic.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.Response.AuthResponse;
import product.management.electronic.Dto.RegisterDto;
import product.management.electronic.Service.UserService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> registerUser(@RequestBody RegisterDto signupRequest){
        AuthResponse response = userService.registerUser(signupRequest);
        return ResponseEntity.ok(response);
    }
}
