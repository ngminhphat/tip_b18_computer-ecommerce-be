package product.management.electronic.services.impl;
import product.management.electronic.entities.User;
import product.management.electronic.services.UserService;
import product.management.electronic.exceptions.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import product.management.electronic.repository.UserRepository;

import java.util.Optional;

import static product.management.electronic.constants.MessageConstant.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    public UserDetails loadUserByUsername(String email) throws BadRequestException {
        User user = userRepository.findUserByEmail(email);
        if (user == null) {
            throw new BadRequestException(FIELD_INVALID);
        }
        return user;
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
                .orElseThrow(() -> new BadRequestException(TOKEN_INVALID ));
    }
    public void save(User user) {
        userRepository.save(user);
    }


}