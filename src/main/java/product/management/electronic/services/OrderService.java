package product.management.electronic.services;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import product.management.electronic.dto.Order.OrderDto;
import product.management.electronic.dto.Order.UpdateOrderDto;
import product.management.electronic.enums.OrderStatus;
import product.management.electronic.enums.PaymentStatus;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    OrderDto updateOrderStatus(UUID orderId, UpdateOrderDto request);
    Page<OrderDto> getOrdersByUser(UUID userId, OrderStatus orderStatus, PaymentStatus paymentStatus, Pageable pageable);
}
