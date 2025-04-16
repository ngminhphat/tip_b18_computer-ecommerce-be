package product.management.electronic.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import product.management.electronic.dto.Category.AddCategoryDto;
import product.management.electronic.entities.Category;
import product.management.electronic.exceptions.BadRequestException;
import product.management.electronic.mapper.CategoryMapper;
import product.management.electronic.repository.CategoryRepository;
import product.management.electronic.services.impl.CategoryServiceImpl;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {
    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private CategoryMapper categoryMapper;

    @InjectMocks
    private CategoryServiceImpl categoryService;

    //Add
    @Test
    public void testAddCategory_Success() {
        AddCategoryDto addCategoryDto = new AddCategoryDto();
        addCategoryDto.setName("Name Category");
        addCategoryDto.setType("Type Category");

        Category category = new Category();
        category.setName(addCategoryDto.getName());
        category.setType(addCategoryDto.getType());

        when(categoryRepository.findByName(addCategoryDto.getName())).thenReturn(null);
        when(categoryMapper.toCreateEntity(addCategoryDto)).thenReturn(category);

        categoryService.addCategory(addCategoryDto);
        verify(categoryRepository).save(category);
    }

    @Test
    public void testAddCategory_Fail_Duplicate_Name() {
        AddCategoryDto addCategoryDto = new AddCategoryDto();
        addCategoryDto.setName("Name Category");
        addCategoryDto.setType("Type Category");

        Category category = new Category();
        category.setName(addCategoryDto.getName());
        category.setType(addCategoryDto.getType());

        when(categoryRepository.findByName(addCategoryDto.getName())).thenReturn(category);
        assertThrows(BadRequestException.class, () -> categoryService.addCategory(addCategoryDto));

        verify(categoryRepository, never()).save(any(Category.class));
    }
}
