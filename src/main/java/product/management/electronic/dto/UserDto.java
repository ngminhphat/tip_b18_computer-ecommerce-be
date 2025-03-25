package product.management.electronic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.sql.Timestamp;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class UserDto {
    private String id;
    private String username;
    private String fullname;
    private String email;
    private String password;
    private String phone;
    private String address;
    private Set<String> roles;
    private Timestamp createAd;
}
