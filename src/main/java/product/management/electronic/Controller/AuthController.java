package product.management.electronic.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.Dto.AuthResponse;
import product.management.electronic.Dto.SignupRequest;
import product.management.electronic.Service.UserService;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final UserService userService;
    @Autowired
    public AuthController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> registerUser(@RequestBody SignupRequest signupRequest){
        AuthResponse response = userService.registerUser(signupRequest);
        return ResponseEntity.ok(response);
    }
}
