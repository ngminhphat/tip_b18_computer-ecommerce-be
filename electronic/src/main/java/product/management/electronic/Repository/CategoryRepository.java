package product.management.electronic.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import product.management.electronic.Entity.Categories;

@Repository
public interface CategoryRepository extends JpaRepository<Categories, Integer> {
}
