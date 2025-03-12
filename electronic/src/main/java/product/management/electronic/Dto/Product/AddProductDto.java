package product.management.electronic.Dto.Product;

public record AddProductDto(
        String name,
        String description,
        double price,
        int quantity,
        int categoryId,
        int brandId
) {
}
