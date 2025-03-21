package product.management.electronic.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import product.management.electronic.entity.user;

public interface UserRepository extends JpaRepository<user,Integer> {
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
}
