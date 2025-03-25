package product.management.electronic.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import product.management.electronic.response.ApiResponse;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class AuthDto {
    private ApiResponse response;

    public AuthDto(int value, String loginSuccessful, LoginDto.UserData userData) {
        this.response = new ApiResponse(value, loginSuccessful, userData);

    }

    @Getter
    @Setter
    @AllArgsConstructor
    public static class UserData {
        private String id;
        private String username;
        private String email;
        private String token;
        private String refreshToken;

        public UserData() {
        }
    }
}
