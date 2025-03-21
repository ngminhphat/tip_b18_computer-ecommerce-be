package product.management.electronic.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import product.management.electronic.entity.user;
import java.util.Optional;


public interface UserRepository extends JpaRepository<user,Integer> {
    Optional<user> findByUsername(String username);
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
    user findUserByEmail(String email);
    Optional<user> findByRefreshToken(String refreshToken);
}
