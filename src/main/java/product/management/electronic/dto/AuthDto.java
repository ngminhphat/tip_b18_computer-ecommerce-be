package product.management.electronic.dto;

import lombok.*;
import product.management.electronic.response.ApiResponse;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class AuthDto {
    private ApiResponse response;

    public AuthDto(int value, String loginSuccessful, AuthDto.UserData userData) {
        this.response = new ApiResponse(value, loginSuccessful, userData);
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserData {
        private UUID id;
        private String username;
        private String email;
        private LocalDateTime createAt;
    }
}
