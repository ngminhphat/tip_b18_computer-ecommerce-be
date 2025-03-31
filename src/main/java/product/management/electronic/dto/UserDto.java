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
    private String phone;
    private String address;
    private Set<String> roles;
    private boolean isActive;
    private LocalDateTime createAt;


}
