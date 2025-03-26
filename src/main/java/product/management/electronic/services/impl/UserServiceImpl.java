package product.management.electronic.services.impl;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import product.management.electronic.dto.AuthDto;
import product.management.electronic.dto.RegisterDto;
import product.management.electronic.dto.UserDto;
import product.management.electronic.entities.User;
import product.management.electronic.exceptions.BadRequestException;
import product.management.electronic.exceptions.ConflictException;
import product.management.electronic.exceptions.ResourceNotFoundException;
import product.management.electronic.mapper.UserMapper;
import product.management.electronic.repository.UserRepository;
import product.management.electronic.services.UserService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import static product.management.electronic.constants.MessageConstant.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final ModelMapper modelMapper;


    @Override
    public UserDetails loadUserByUsername(String username) throws ResourceNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User with username " + username + " not found"));

        List<GrantedAuthority> authorities = user.getRole().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName().name()))
                .collect(Collectors.toList());

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                authorities
        );
    }

    public User findByUsername(String username) {
        Optional<User> optionalUser = userRepository.findByUsername(username);
        if (!optionalUser.isPresent()) {
            throw new BadRequestException(VALUE_NO_EXIST);
        }
        return optionalUser.get();
    }

    public User getUserByRefreshToken(String refreshToken) {
        return userRepository.findByRefreshToken(refreshToken)
                .orElseThrow(() -> new BadRequestException(TOKEN_INVALID));
    }

    public void save(User user) {
        userRepository.save(user);
    }

    public AuthDto registerUser(RegisterDto request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ConflictException("Username already registered! " + request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already registered! " + request.getEmail());
        }
        User user = userMapper.toEntity(request);
        userRepository.save(user);
        AuthDto.UserData userData = new AuthDto.UserData(user.getId(), user.getUsername(), user.getEmail(), LocalDateTime.now());
        return new AuthDto(201, "User registered successfully!", userData);
    }

    @Override
    public List<UserDto> getAllUsers() {
        return UserMapper.toListDto(userRepository.findAll());
    }

    @Override
    public UserDto getUserById(String id) {
        Optional<User> user = userRepository.findUserById(UUID.fromString(id));
        if (user.isPresent()) {
            return UserMapper.toDto(user.get());
        } else {
            throw new BadRequestException(VALUE_NO_EXIST);
        }
    }
}