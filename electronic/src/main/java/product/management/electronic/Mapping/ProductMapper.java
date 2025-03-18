package product.management.electronic.Mapping;

import product.management.electronic.Dto.Product.AddProductDto;
import product.management.electronic.Entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public Product toEntity(AddProductDto dto) {
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setDescription(dto.getDescription());
        return product;
    }
}

