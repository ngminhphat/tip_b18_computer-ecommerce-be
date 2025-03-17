package product.management.electronic.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import product.management.electronic.Entity.user;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<user,Integer> {
    Optional<user> findByusername(String user);
}
