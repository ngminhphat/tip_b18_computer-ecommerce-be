package product.management.electronic.services;

import product.management.electronic.dto.Order.OrderResponseDto;
import product.management.electronic.dto.Order.UpdateOrderDto;
import product.management.electronic.entities.Order;

import java.util.UUID;

public interface OrderService {
    OrderResponseDto updateOrderStatus(UUID orderId, UpdateOrderDto request);
}
