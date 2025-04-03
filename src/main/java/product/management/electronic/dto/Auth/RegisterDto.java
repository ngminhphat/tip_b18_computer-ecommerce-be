package product.management.electronic.dto.Auth;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class RegisterDto {
    private String username;
    private String fullname;
    private String email;
    private String password;
    private String phone;
    private String address;
    private Set<String> roles;
}
