package product.management.electronic.services;
import jakarta.mail.MessagingException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import product.management.electronic.dto.AuthDto;
import product.management.electronic.dto.RegisterDto;
import product.management.electronic.entities.User;

import java.io.IOException;

public interface UserService {
    UserDetails loadUserByUsername(String email);

    User findByUsername(String username);

    User getUserByRefreshToken(String refreshToken);

    void save(User user);

    AuthDto registerUser(RegisterDto request) throws MessagingException, IOException;
    AuthDto changePassword(String username, String oldPassword, String newPassword);
    void forgotPassword(String email) throws MessagingException, IOException;
    void sendEmailResetPassword(String to, String subject,String content,String username) throws MessagingException, IOException;
    String generateRandomPassword();
    void sendEmailActivation(String to, String username,String token) throws MessagingException, IOException;
    void activateAccount(String token);
}
