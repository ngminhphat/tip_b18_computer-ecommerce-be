package product.management.electronic.services;

import org.springframework.security.core.userdetails.UserDetails;
import product.management.electronic.entities.User;

public interface UserService {
    UserDetails loadUserByUsername(String email);
    User findByUsername(String username);
    User getUserByRefreshToken(String refreshToken);
    void save(User user);
}
