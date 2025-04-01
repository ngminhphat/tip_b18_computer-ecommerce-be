package product.management.electronic.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import product.management.electronic.dto.AddProductDto;
import product.management.electronic.dto.ProductDto;
import product.management.electronic.entities.Category;
import product.management.electronic.entities.Product;
import product.management.electronic.exceptions.ConflictException;
import product.management.electronic.mapper.ProductMapper;
import product.management.electronic.repository.ProductRepository;
import product.management.electronic.services.CategoryService;
import product.management.electronic.services.ProductService;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryService categoryService;
    private final ProductMapper productMapper;

    @Transactional
    public ProductDto addProduct(AddProductDto addProductDto) {
        if (productRepository.existsBySku(addProductDto.getSku())) {
            throw new ConflictException("SKU already exists");
        }
        Category category = categoryService.getCategoryById(addProductDto.getCategoryId());
        Product product = productMapper.toEntity(addProductDto, category);
        return productMapper.toDTO(productRepository.save(product));
    }
}