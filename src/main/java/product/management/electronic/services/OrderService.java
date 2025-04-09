package product.management.electronic.services;

import product.management.electronic.dto.Order.OrderCreateRequestDto;
import product.management.electronic.dto.Order.OrderResponseDto;
import product.management.electronic.entities.Order;

import java.util.UUID;

public interface OrderService {
    public OrderResponseDto createOrderFromCart(OrderCreateRequestDto dto, UUID userId);
}
