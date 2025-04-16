package product.management.electronic.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.MethodArgumentNotValidException;
import product.management.electronic.dto.Category.AddCategoryDto;
import product.management.electronic.dto.Category.CategoryDto;
import product.management.electronic.dto.Category.UpdateCategoryDto;
import product.management.electronic.exceptions.GlobalExceptionHandler;
import product.management.electronic.exceptions.ResourceNotFoundException;
import product.management.electronic.services.CategoryService;
import org.springframework.security.test.context.support.WithMockUser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class CategoryControllerTest {

    @Mock
    private CategoryService categoryService;

    @InjectMocks
    private CategoryController categoryController;
    private MockMvc mockMvc;
    private ObjectMapper objectMapper;
    private final UUID CATEGORY_ID_1 = UUID.fromString("11111111-1111-1111-1111-111111111111");
    private final UUID CATEGORY_ID_2 = UUID.fromString("22222222-2222-2222-2222-222222222222");
    private final UUID CATEGORY_ID_UPDATE = UUID.fromString("33333333-3333-3333-3333-333333333333");
    private final UUID CATEGORY_ID_DELETE = UUID.fromString("44444444-4444-4444-4444-444444444444");

    @BeforeEach
    public void setup() {
        this.mockMvc = MockMvcBuilders
                .standaloneSetup(categoryController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        this.objectMapper = new ObjectMapper();
    }

    @Test
    void testAddCategory_Success() throws Exception {
        AddCategoryDto addCategoryDto = new AddCategoryDto();
        addCategoryDto.setName("New Category");
        addCategoryDto.setType("Product");
        doNothing().when(categoryService).addCategory(any(AddCategoryDto.class));
        mockMvc.perform(post("/api/categories/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(addCategoryDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.statusCode").value(HttpStatus.CREATED.value()));
        verify(categoryService, times(1)).addCategory(any(AddCategoryDto.class));
    }

    @Test
    void testAddCategory_InvalidFormat() throws Exception {
        String invalidJson = "{}";
        AddCategoryDto emptyDto = new AddCategoryDto();
        doThrow(new IllegalArgumentException("Invalid category data"))
                .when(categoryService).addCategory(any(AddCategoryDto.class));
        mockMvc.perform(post("/api/categories/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidJson))
                .andExpect(status().isBadRequest());
    }

    @WithMockUser(roles = "ADMIN")
    @Test
    void testAddCategory_DuplicateName() throws Exception {
        AddCategoryDto addCategoryDto = new AddCategoryDto();
        addCategoryDto.setName("Existing Category");
        addCategoryDto.setType("Product");
        doThrow(new IllegalArgumentException("Category with this name already exists"))
                .when(categoryService).addCategory(any(AddCategoryDto.class));
        mockMvc.perform(post("/api/categories/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(addCategoryDto)))
                .andExpect(status().isBadRequest());
        verify(categoryService, times(1)).addCategory(any(AddCategoryDto.class));
    }

}