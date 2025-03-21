package product.management.electronic.service;

import org.springframework.security.core.userdetails.UserDetails;
import product.management.electronic.entity.user;

public interface UserService {
    UserDetails loadUserByUsername(String email);
    user findByUsername(String username);
    user getUserByRefreshToken(String refreshToken);
    void save(user user);
}
