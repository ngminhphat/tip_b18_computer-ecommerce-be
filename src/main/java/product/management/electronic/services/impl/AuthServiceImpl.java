package product.management.electronic.services.impl;

import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import product.management.electronic.dto.AuthenticationDto;
import product.management.electronic.dto.LoginDto;
import product.management.electronic.entities.User;
import product.management.electronic.exceptions.ResourceNotFoundException;
import product.management.electronic.exceptions.UnauthorizedException;
import product.management.electronic.services.AuthService;
import product.management.electronic.services.JwtTokenService;
import product.management.electronic.services.UserService;
import product.management.electronic.exceptions.BadRequestException;
import product.management.electronic.repository.UserRepository;

import static product.management.electronic.constants.MessageConstant.TOKEN_INVALID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public LoginDto login(AuthenticationDto authenticationDto) {
        User user = userRepository.findByUsername(authenticationDto.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid username or password"));

        if (!passwordEncoder.matches(authenticationDto.getPassword(), user.getPassword())) {
            throw new BadRequestException(TOKEN_INVALID);
        }

        String jwtToken = jwtTokenService.createToken(user.getUsername());
        String refreshToken = jwtTokenService.createRefreshToken(jwtToken);
        user.setRefreshToken(refreshToken);
        userRepository.save(user);
        LoginDto.UserData userData = new LoginDto.UserData(
                (long)user.getId(),
                user.getUsername(),
                user.getEmail(),
                jwtToken,
                refreshToken
        );

        return new LoginDto(HttpStatus.OK.value(), "Login successful", userData);
    }

    public void logout(String authorizationHeader) {
        if (jwtTokenService.verifyExpiration(authorizationHeader)) {
            User user = userService.getUserByRefreshToken(authorizationHeader);
            if (user == null) {
                throw new UnauthorizedException(TOKEN_INVALID);
            }
            user.setRefreshToken(null);
            userService.save(user);
        }
    }
}
