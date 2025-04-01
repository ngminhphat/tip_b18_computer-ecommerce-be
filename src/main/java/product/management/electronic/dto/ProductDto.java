
package product.management.electronic.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductDto {
    private UUID id;
    private String name;
    private String sku;
    private String description;
    private String brand;
    private BigDecimal price;
    private int quantity;
    private String thumbnail;
    private List<String> images;
    private UUID categoryId;
    private boolean isFeatured;

}

package product.management.electronic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import product.management.electronic.entities.Category;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class ProductDto {
    private UUID id;
    private String name;
    private String sku;
    private String description;
    private String brand;
    private BigDecimal price;
    private int quantity;
    private String thumbnail;
    private List<String> images;
    private String category;
    private boolean isFeatured;
}