package product.management.electronic.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import product.management.electronic.Dto.AuthenticationDto;
import product.management.electronic.Dto.LoginResponseDto;
import product.management.electronic.service.AuthService;
import product.management.electronic.service.JwtTokenService;
import product.management.electronic.service.UserService;
import product.management.electronic.exceptions.BadRequestException;
import product.management.electronic.repository.UserRepository;
import product.management.electronic.entity.user;

import static product.management.electronic.constant.MessageConstant.TOKEN_INVALID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public LoginResponseDto login(AuthenticationDto authenticationDto) {
        user user = userRepository.findByUsername(authenticationDto.getUsername())
                .orElseThrow(() -> new BadRequestException("Invalid username or password"));

        if (!passwordEncoder.matches(authenticationDto.getPassword(), user.getPassword())) {
            throw new BadRequestException("Invalid username or password");
        }

        String jwtToken = jwtTokenService.createToken(user.getUsername());
        String refreshToken = jwtTokenService.createRefreshToken(jwtToken);
        user.setRefreshToken(refreshToken);
        userRepository.save(user);

        LoginResponseDto.UserData userData = new LoginResponseDto.UserData(
                (long)user.getId(),
                user.getUsername(),
                user.getEmail(),
                jwtToken,
                refreshToken
        );

        return new LoginResponseDto(200, "Login successful!", userData);
    }

    public void logout(String authorizationHeader) {
        if (jwtTokenService.verifyExpiration(authorizationHeader)) {
            user user = userService.getUserByRefreshToken(authorizationHeader);
            if (user == null) {
                throw new BadRequestException(TOKEN_INVALID);
            }
            user.setRefreshToken(null);
            userService.save(user);
        }
    }
}
