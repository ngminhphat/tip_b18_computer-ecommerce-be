package product.management.electronic.dto;
import lombok.Data;
import java.util.Set;
import product.management.electronic.entities.Role;


@Data
public class AuthorizationDto {
    private Token token;
    private UserDto user;

    public AuthorizationDto(String accessToken, String refreshToken, int id, String username, boolean isActive, Set<Role> roles) {
        this.token = new Token(accessToken, refreshToken);
        this.user = new UserDto(id, username, isActive, roles);
    }
    @Data
    public static class Token {
        private String accessToken;
        private String refreshToken;

        public Token(String accessToken, String refreshToken) {
            this.accessToken = accessToken;
            this.refreshToken = refreshToken;
        }
    }

    @Data
    public static class UserDto {
        private int id;
        private String username;
        private boolean isActive;
        private Set<Role> roles;

        public UserDto(int id, String username, boolean isActive, Set<Role> roles) {
            this.id = id;
            this.username = username;
            this.isActive = isActive;
            this.roles = roles;
        }
    }
}