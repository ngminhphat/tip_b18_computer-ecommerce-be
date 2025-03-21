package product.management.electronic.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import product.management.electronic.entity.user;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<user,Integer> {
    Optional<user> findByUsername(String username);
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
    user findUserByEmail(String email);
    Optional<user> findByRefreshToken(String refreshToken);
}
