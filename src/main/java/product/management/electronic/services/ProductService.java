package product.management.electronic.services;

import product.management.electronic.dto.ProductDto;
import product.management.electronic.entities.Product;

import java.util.List;

public interface ProductService {
    List<ProductDto> getProducts(int page, int size,boolean sort, String sortBy);
    List<ProductDto> getByName(String name,int page, int size, boolean sort, String sortBy);
}
