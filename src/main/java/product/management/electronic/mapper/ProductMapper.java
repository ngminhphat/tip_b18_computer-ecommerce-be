package product.management.electronic.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import product.management.electronic.dto.ProductDto;
import product.management.electronic.entities.Product;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProductMapper {
    private static final ModelMapper modelMapper = new ModelMapper();

    public ProductDto toDto(Product product) {
        return modelMapper.map(product, ProductDto.class);
    }

    public List<ProductDto> toDtoList(List<Product> products) {
        return products.stream().map(
                product -> new ProductDto(
                        product.getId(),
                        product.getName(),
                        product.getSku(),
                        product.getDescription(),
                        product.getBrand(),
                        product.getPrice(),
                        product.getQuantity(),
                        product.getThumbnail(),
                        product.getImages(),
                        product.getCategory() != null ? product.getCategory().getName() : null,
                        product.isFeatured()
                        ))
                .collect(Collectors.toList());
    }
}
