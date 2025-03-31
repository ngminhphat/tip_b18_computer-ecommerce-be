package product.management.electronic.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import product.management.electronic.entities.Category;

import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface CategoryRepository extends JpaRepository<Category, String> {
}