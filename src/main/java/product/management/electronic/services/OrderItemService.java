package product.management.electronic.services;

import product.management.electronic.entities.OrderItem;
import java.math.BigDecimal;

public interface OrderItemService {
    void setUnitPrice(OrderItem item, BigDecimal price);
    void calculateTotalPrice(OrderItem item);
}
