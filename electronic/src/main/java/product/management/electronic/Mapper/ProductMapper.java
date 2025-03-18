package product.management.electronic.Mapper;

import product.management.electronic.Dto.Product.ProductDto;
import product.management.electronic.Entity.Product;

public class ProductMapper {
    public static ProductDto toDTO(Product product){
        return new ProductDto(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory() != null ? String.valueOf(product.getCategory()) : null,
                product.isFeatured(),
                product.getCreatedAt()
        );
    }
}
