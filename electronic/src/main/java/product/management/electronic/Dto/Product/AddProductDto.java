package product.management.electronic.Dto.Product;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddProductDto {
    private String name;
    private String description;
    private double price;
    private int quantity;
    private int categoryId;
    private String brand;
    private String sku;
}
