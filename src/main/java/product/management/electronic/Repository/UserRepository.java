package product.management.electronic.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import product.management.electronic.entity.User;

public interface UserRepository extends JpaRepository<User,Integer> {
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
}
