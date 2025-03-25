package product.management.electronic.services;

import product.management.electronic.dto.AuthenticationDto;
import product.management.electronic.dto.LoginDto;


public interface AuthService {
    LoginDto login(AuthenticationDto authenticationDto);

    void logout(String authorizationHeader);
}
