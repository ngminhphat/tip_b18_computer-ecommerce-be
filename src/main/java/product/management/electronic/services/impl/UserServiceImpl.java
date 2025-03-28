package product.management.electronic.services.impl;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import product.management.electronic.dto.AuthDto;
import product.management.electronic.dto.RegisterDto;
import product.management.electronic.dto.UpdateUserDto;
import product.management.electronic.dto.UserDto;
import product.management.electronic.entities.User;
import product.management.electronic.exceptions.BadRequestException;
import product.management.electronic.exceptions.ConflictException;
import product.management.electronic.exceptions.ForbiddenException;
import product.management.electronic.exceptions.ResourceNotFoundException;
import product.management.electronic.mapper.UserMapper;
import product.management.electronic.repository.UserRepository;
import product.management.electronic.services.UserService;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static product.management.electronic.constants.MessageConstant.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserDetails loadUserByUsername(String username) throws ResourceNotFoundException {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException(USER_NOTFOUND));
        List<GrantedAuthority> authorities = user.getRole().stream().map(role -> new SimpleGrantedAuthority(role.getName().name())).collect(Collectors.toList());
        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), authorities);
    }

    public UserDto findByUsername(String username) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new BadRequestException(VALUE_NO_EXIST));
        return userMapper.toLoginDto(user);
    }

    public User getUserByRefreshToken(String refreshToken) {
        return userRepository.findByRefreshToken(refreshToken).orElseThrow(() -> new BadRequestException(TOKEN_INVALID));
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
        return new AuthDto(user.getId(), user.getUsername(), user.getEmail(), user.getCreateAt());
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userMapper.toListDto(userRepository.findAll());
    }

    @Override
    public UserDto getUserById(String id) {
        User user = userRepository.findUserById(UUID.fromString(id)).orElseThrow(() -> new BadRequestException(VALUE_NO_EXIST));
        return userMapper.toDto(user);
    }

    @Override
    public UserDto updateUserById(String id, UpdateUserDto request) {
        User user = userRepository.findUserById(UUID.fromString(id)).orElseThrow(() -> new BadRequestException(VALUE_NO_EXIST));
        user.setFullname(request.getFullname());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        userRepository.save(user);
        return userMapper.toDto(user);
    }

    public String getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userRepository.findByUsername(authentication.getName()).orElseThrow(() -> new ResourceNotFoundException(USER_NOTFOUND));
        return user.getId().toString();
    }
}
