package product.management.electronic.services.impl;


import org.springframework.stereotype.Service;
import product.management.electronic.dto.CategoryDto;
import product.management.electronic.mapper.CategoryMapper;
import product.management.electronic.repository.CategoryRepository;
import product.management.electronic.services.CategoryService;

import java.util.List;

@Service

public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<CategoryDto> getAllCategories() {
        return CategoryMapper.toListDto(categoryRepository.findAll());
    }

}
