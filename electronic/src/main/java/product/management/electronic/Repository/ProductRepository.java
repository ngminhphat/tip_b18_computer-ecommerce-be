package product.management.electronic.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import product.management.electronic.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
