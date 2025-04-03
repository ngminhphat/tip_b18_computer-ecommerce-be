package product.management.electronic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import product.management.electronic.entities.Cart;

import java.util.UUID;

public interface CartRepository extends JpaRepository<Cart, UUID> {
}