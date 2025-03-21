package product.management.electronic.Service;
import product.management.electronic.exceptions.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import product.management.electronic.Repository.UserRepository;
import product.management.electronic.entity.user;
import product.management.electronic.mapper.UserMapper;

import java.util.Optional;

import static product.management.electronic.constant.MessageConstant.FIELD_INVALID;
import static product.management.electronic.constant.MessageConstant.VALUE_NO_EXIST;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserDetails loadUserByUsername(String email) throws BadRequestException {
        user user = userRepository.findUserByEmail(email);
        if (user == null) {
            throw new BadRequestException(FIELD_INVALID);
        }
        return user;
    }
    public user findByUsername(String username) {
        Optional<user> optionalUser = userRepository.findByUsername(username);
        if (!optionalUser.isPresent()) {
            throw new BadRequestException(VALUE_NO_EXIST);
        }
        return optionalUser.get();
    }

    public user getUserByRefreshToken(String refreshToken) {
        return userRepository.findByRefreshToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));
    }
    public void save(user user) {
        userRepository.save(user);
    }


}