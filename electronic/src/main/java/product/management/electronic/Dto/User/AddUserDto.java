package product.management.electronic.Dto.User;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddUserDto {
    private String fullname;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String address;
}
