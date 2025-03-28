package product.management.electronic.services;
import org.springframework.security.core.userdetails.UserDetails;
import product.management.electronic.dto.AuthDto;
import product.management.electronic.dto.RegisterDto;
import product.management.electronic.dto.UpdateUserDto;
import product.management.electronic.dto.UserDto;
import product.management.electronic.entities.User;
import java.util.List;

public interface UserService {
    UserDetails loadUserByUsername(String username);

    UserDto findByUsername(String username);

    User getUserByRefreshToken(String refreshToken);

    void save(User user);

    AuthDto registerUser(RegisterDto request);

    List<UserDto> getAllUsers();

    UserDto getUserById(String id);

    UserDto updateUserById(String id, UpdateUserDto request, String currentUsername,boolean isAdmin);


}
