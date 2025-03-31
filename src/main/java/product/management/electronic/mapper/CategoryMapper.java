package product.management.electronic.mapper;

import org.springframework.stereotype.Component;
import product.management.electronic.entities.Category;
import product.management.electronic.dto.CategoryDto;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CategoryMapper {
    public static CategoryDto toDto(Category category) {
        return CategoryDto.builder()
                .id(category.getId())
                .name(category.getName())
                .type(category.getType())
                .build();
    }

    public static Category toEntity(CategoryDto dto) {
        Category category = new Category();
        category.setId(dto.getId());
        category.setName(dto.getName());
        category.setType(dto.getType());
        return category;
    }

    public static List<CategoryDto> toListDto(List<Category> categories) {
        return categories.stream()
                .map(CategoryMapper::toDto)
                .collect(Collectors.toList());
    }

}
