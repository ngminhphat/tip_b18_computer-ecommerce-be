package product.management.electronic.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import product.management.electronic.entities.Order;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
