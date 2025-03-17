package product.management.electronic.Service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import product.management.electronic.Dto.User.AddUserDto;
import product.management.electronic.Entity.user;
import product.management.electronic.Repository.UserRepository;

import java.util.List;
@Service
public class UserService {
    private final UserRepository userRepository;
    private final ModelMapper mapper;
    public UserService(UserRepository userRepository, ModelMapper mapper) {
        this.userRepository = userRepository;
        this.mapper = mapper;
    }
    public user addUser(AddUserDto addUserDto){
        user useradd = mapper.map(addUserDto, user.class);
        return userRepository.save(useradd);
    }
    public List<user> getAllUser(){
        return userRepository.findAll();
    }
    //Hàm đăng nhập, còn thiếu mật khẩu
    public user getNameUser(String user){
        return userRepository.findByusername(user).orElseThrow(() -> new RuntimeException("Username is already"));
    }
}
