package product.management.electronic.Response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AuthResponse {
    private int status;
    private String message;
    private UserData data;

    @Getter
    @Setter
    @AllArgsConstructor
    public static class UserData {
        private Long id;
        private String username;
        private String email;
        private String token;
        private String refreshToken;
        public UserData() {}
    }
}
