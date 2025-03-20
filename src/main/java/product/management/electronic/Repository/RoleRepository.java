package product.management.electronic.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import product.management.electronic.entity.Role;
import product.management.electronic.entity.RoleType;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Integer> {
    Optional<Role> findByName(RoleType name);
}
