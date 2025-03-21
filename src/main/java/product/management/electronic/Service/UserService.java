package product.management.electronic.Service;

import org.springframework.security.core.userdetails.UserDetails;
import product.management.electronic.Entity.user;

public interface UserService {
    UserDetails loadUserByUsername(String email);
    user findByUsername(String username);
    user getUserByRefreshToken(String refreshToken);
    void save(user user);
}
