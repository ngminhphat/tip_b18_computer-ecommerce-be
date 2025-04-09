package product.management.electronic.services.impl;

import product.management.electronic.entities.OrderItem;
import product.management.electronic.services.OrderItemService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OrderItemServiceImpl implements OrderItemService {

    @Override
    public void setUnitPrice(OrderItem item, BigDecimal price) {
        if (item != null && price != null) {
            item.setUnitPrice(price.doubleValue());
        }
    }
    @Override
    public void calculateTotalPrice(OrderItem item) {
        if (item != null) {
            item.setTotalPrice(item.getUnitPrice() * item.getQuantity());
        }
    }
}
