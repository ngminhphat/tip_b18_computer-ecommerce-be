package product.management.electronic.services;

import product.management.electronic.dto.Order.OrderDto;
import product.management.electronic.dto.Order.UpdateOrderDto;

import java.util.UUID;

public interface OrderService {
    OrderDto updateOrderStatus(UUID orderId, UpdateOrderDto request);
}
