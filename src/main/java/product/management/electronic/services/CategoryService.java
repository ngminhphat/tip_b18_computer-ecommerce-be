package product.management.electronic.services;

import product.management.electronic.dto.CategoryDto;

import java.util.List;
public interface CategoryService {
    List<CategoryDto> getAllCategories();

    List<CategoryDto> findByType (String type) ;
}