package product.management.electronic.Controller;

import org.apache.catalina.User;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.Dto.User.AddUserDto;
import product.management.electronic.Entity.user;
import product.management.electronic.Repository.UserRepository;
import product.management.electronic.Service.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping()
    public List<user> getAll(){
        return userService.getAllUser();
    }
    @PostMapping()
    public user add(@RequestBody AddUserDto addUserDto){
        return userService.addUser(addUserDto);
    }
    @GetMapping("/{users}")
    public user getName(String user){
        return userService.getNameUser(user);
    }
}
