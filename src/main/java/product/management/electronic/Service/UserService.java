package product.management.electronic.Service;

import product.management.electronic.Dto.RegisterDto;
import product.management.electronic.Response.AuthResponse;

public interface UserService {
    AuthResponse registerUser(RegisterDto request);
}
