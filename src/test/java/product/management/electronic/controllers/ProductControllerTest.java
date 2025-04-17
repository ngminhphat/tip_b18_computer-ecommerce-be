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
import product.management.electronic.dto.Product.AddProductDto;
import product.management.electronic.dto.Product.ProductDto;
import product.management.electronic.exceptions.GlobalExceptionHandler;
import product.management.electronic.services.ProductService;
import product.management.electronic.response.ApiResponse;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class ProductControllerTest {

    @Mock
    private ProductService productService;

    @InjectMocks
    private ProductController productController;

    private MockMvc mockMvc;
    private ObjectMapper objectMapper;
    private final UUID PRODUCT_ID = UUID.fromString("11111111-1111-1111-1111-111111111111");

    @BeforeEach
    public void setup() {
        this.mockMvc = MockMvcBuilders
                .standaloneSetup(productController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
        this.objectMapper = new ObjectMapper();
    }

    @Test
    void testAddProduct_Success() throws Exception {
        AddProductDto addProductDto = new AddProductDto();
        addProductDto.setName("New Product");
        addProductDto.setSku("P12345");
        addProductDto.setPrice(new BigDecimal("100.00"));
        addProductDto.setQuantity(10);
        addProductDto.setBrand("BrandName");
        addProductDto.setCategoryId(UUID.randomUUID());
        addProductDto.setFeatured(true);

        doNothing().when(productService).addProduct(any(AddProductDto.class));

        mockMvc.perform(post("/api/products/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(addProductDto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.statusCode").value(HttpStatus.CREATED.value()));

        verify(productService, times(1)).addProduct(any(AddProductDto.class));
    }

    @Test
    void testAddProduct_InvalidQuantity() throws Exception {
        AddProductDto addProductDto = new AddProductDto();
        addProductDto.setName("New Product");
        addProductDto.setSku("P12345");
        addProductDto.setPrice(new BigDecimal("100.00"));
        addProductDto.setQuantity(-10); // Invalid quantity
        addProductDto.setBrand("BrandName");
        addProductDto.setCategoryId(UUID.randomUUID());
        addProductDto.setFeatured(true);

        mockMvc.perform(post("/api/products/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(addProductDto)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.statusCode").value(HttpStatus.BAD_REQUEST.value()))
                .andExpect(jsonPath("$.message").value("Quantity must be greater than zero"));

        verify(productService, times(0)).addProduct(any(AddProductDto.class));
    }
}
