package product.management.electronic.Service;

import product.management.electronic.Dto.AuthenticationDto;
import product.management.electronic.Response.AuthResponse;


public interface AuthService {
    AuthResponse login(AuthenticationDto authenticationDto);
    void logout(String authorizationHeader);
}
