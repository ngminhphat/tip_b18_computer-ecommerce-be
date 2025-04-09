package product.management.electronic.services;

import product.management.electronic.dto.Order.OrderCreateRequestDto;
import product.management.electronic.dto.Order.OrderResponseDto;
import product.management.electronic.entities.Order;
import product.management.electronic.dto.Order.OrderDto;
import product.management.electronic.dto.Order.UpdateOrderDto;

import java.util.UUID;

public interface OrderService {
    public OrderDto createOrderFromCart(OrderCreateRequestDto dto, UUID userId);
    OrderDto updateOrderStatus(UUID orderId, UpdateOrderDto request);
}
