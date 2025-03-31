package product.management.electronic.services;

import product.management.electronic.dto.CategoryDto;
import product.management.electronic.entities.Category;

import java.util.List;
public interface CategoryService {
    List<CategoryDto> getAllCategories();

    List<CategoryDto> findByType (String type);

    void addCategory(CategoryDto categoryDto);

    Category findCategoryByName(String name);
}