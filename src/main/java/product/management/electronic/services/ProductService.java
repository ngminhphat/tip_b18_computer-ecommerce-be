package product.management.electronic.services;

import product.management.electronic.dto.AddProductDto;
import product.management.electronic.dto.ProductDto;

public interface ProductService {
    ProductDto addProduct(AddProductDto addProductDto);
}

