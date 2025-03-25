package product.management.electronic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import product.management.electronic.response.ApiResponse;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginDto {
    private ApiResponse response;

    public LoginDto(int value, String loginSuccessful, UserData userData) {
        this.response = new ApiResponse(value, loginSuccessful, userData);

    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserData {
        private UUID id;
        private String username;
        private String email;
        private String accessToken;
        private String refreshToken;
    }
}
