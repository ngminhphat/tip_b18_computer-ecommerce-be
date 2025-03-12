package product.management.electronic.Repository;

import org.apache.catalina.User;
import product.management.electronic.Dto.User.AddUserDto;

import java.util.List;

public interface UserRepository {
    public AddUserDto save(AddUserDto user);
    public User findByUsername(String username);
    public List<User> findAll();
    public User findById(int id);
    public void ForgotPassword(String email);
    public AddUserDto update(AddUserDto user,String email);
    public User delete(int id);
}
