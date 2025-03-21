package product.management.electronic.service;

import product.management.electronic.Dto.AuthenticationDto;
import product.management.electronic.Dto.LoginResponseDto;


public interface AuthService {
    LoginResponseDto login(AuthenticationDto authenticationDto);
    void logout(String authorizationHeader);
}
