package product.management.electronic.service.impl;
import product.management.electronic.service.UserService;
import product.management.electronic.exceptions.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import product.management.electronic.repository.UserRepository;
import product.management.electronic.entity.user;
import java.util.Optional;

import static product.management.electronic.constant.MessageConstant.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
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
                .orElseThrow(() -> new BadRequestException(TOKEN_INVALID ));
    }
    public void save(user user) {
        userRepository.save(user);
    }


}