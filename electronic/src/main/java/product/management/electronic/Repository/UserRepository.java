package product.management.electronic.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import product.management.electronic.Entity.user;

public interface UserRepository extends JpaRepository<user,Integer> {

}
