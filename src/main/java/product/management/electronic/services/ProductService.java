package product.management.electronic.services;

import product.management.electronic.dto.AddProductDto;
import product.management.electronic.dto.ProductDto;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    ProductDto addProduct(AddProductDto addProductDto);
    List<ProductDto> getProducts(int page, int size,boolean sort, String sortBy);
    List<ProductDto> getByName(String name,int page, int size, boolean sort, String sortBy);
    void deleteById(UUID id);
    ProductDto getById(UUID uuid);
}