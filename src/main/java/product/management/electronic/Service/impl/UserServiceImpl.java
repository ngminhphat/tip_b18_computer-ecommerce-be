package product.management.electronic.Service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import product.management.electronic.Dto.RegisterDto;
import product.management.electronic.Repository.UserRepository;
import product.management.electronic.Response.AuthResponse;
import product.management.electronic.Service.UserService;
import product.management.electronic.entity.user;
import product.management.electronic.exceptions.ConflictException;
import product.management.electronic.mapper.UserMapper;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public AuthResponse registerUser(RegisterDto request) {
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
