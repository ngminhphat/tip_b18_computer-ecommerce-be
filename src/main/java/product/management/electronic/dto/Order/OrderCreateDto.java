package product.management.electronic.dto.Order;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderCreateDto {
    private UUID userId;
    private String shippingAddress;
    private String note;
}