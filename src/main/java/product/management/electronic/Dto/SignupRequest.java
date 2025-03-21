package product.management.electronic.Dto;

import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.Set;

@Getter
@Setter
public class SignupRequest {
    private String username;
    private String fullname;
    private String email;
    private String password;
    private String phone;
    private String address;
    private Set<String> roles;
    private Timestamp createAd;
}
