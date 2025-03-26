package product.management.electronic.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.sql.Timestamp;
import java.time.LocalDateTime;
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
    @JsonIgnore
    private String password;
    private String phone;
    private String address;
    private Set<String> roles;
    private LocalDateTime createAt;

}
