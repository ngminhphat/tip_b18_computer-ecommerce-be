package product.management.electronic.Controller;

import product.management.electronic.Repository.UserRepository;

public class UserController {
    private UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}
