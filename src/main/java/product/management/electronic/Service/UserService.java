package product.management.electronic.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import product.management.electronic.Dto.AuthResponse;
import product.management.electronic.Dto.SignupRequest;
import product.management.electronic.Repository.UserRepository;
import product.management.electronic.entity.user;
import product.management.electronic.exceptions.ConflictException;
import product.management.electronic.exceptions.GlobalExceptionHandler;
import product.management.electronic.exceptions.ResourceNotFoundException;
import product.management.electronic.mapper.UserMapper;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public AuthResponse registerUser(SignupRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ConflictException("Username already registered! "+request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already registered! "+request.getEmail());
        }
        user user = userMapper.toEntity(request);
        userRepository.save(user);
        return new AuthResponse("User registered successfully!");
    }
}
