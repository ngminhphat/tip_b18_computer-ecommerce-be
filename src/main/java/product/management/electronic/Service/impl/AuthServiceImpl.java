package product.management.electronic.Service.impl;
import org.springframework.security.crypto.password.PasswordEncoder;
import product.management.electronic.Dto.AuthenticationDto;
import product.management.electronic.Service.AuthService;
import product.management.electronic.Service.JwtTokenService;
import product.management.electronic.Service.UserService;
import product.management.electronic.Exceptions.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import product.management.electronic.Response.AuthResponse;
import product.management.electronic.Repository.UserRepository;
import product.management.electronic.Entity.user;
import lombok.extern.slf4j.Slf4j;
import static product.management.electronic.Constant.MessageConstant.TOKEN_INVALID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenService jwtTokenService;

    public AuthResponse login(AuthenticationDto authenticationDto) {
        user user = userRepository.findByUsername(authenticationDto.getUsername())
                .orElseThrow(() -> new BadRequestException("Invalid username or password"));

        if (!passwordEncoder.matches(authenticationDto.getPassword(), user.getPassword())) {
            throw new BadRequestException("Invalid username or password");
        }
        String jwtToken = jwtTokenService.createToken(user.getUsername());
        String refreshToken = jwtTokenService.createRefreshToken(jwtToken);
        user.setRefreshToken(refreshToken);
        userRepository.save(user);
        AuthResponse.UserData userData = new AuthResponse.UserData(
                (long) user.getId(),
                user.getUsername(),
                user.getEmail(),
                jwtToken,
                refreshToken
        );
        return new AuthResponse(200, "Login successful!", userData);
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


