package product.management.electronic.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import product.management.electronic.dto.Order.OrderDto;
import product.management.electronic.dto.Order.UpdateOrderDto;
import product.management.electronic.entities.Order;
import product.management.electronic.enums.OrderStatus;
import product.management.electronic.enums.PaymentStatus;
import product.management.electronic.exceptions.ResourceNotFoundException;
import product.management.electronic.mapper.OrderMapper;
import product.management.electronic.repository.OrderRepository;
import product.management.electronic.services.OrderService;

import java.util.UUID;

import static product.management.electronic.constants.MessageConstant.ORDER_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderDto updateOrderStatus(UUID orderId, UpdateOrderDto request) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException(ORDER_NOT_FOUND));
        OrderStatus newOrderStatus = request.getOrderStatus();
        PaymentStatus newPaymentStatus = request.getPaymentStatus();
        if (newOrderStatus != null) {
            order.setOrderStatus(newOrderStatus);
        }
        if (newPaymentStatus != null) {
            order.setPaymentStatus(newPaymentStatus);
        }
        Order updatedOrder = orderRepository.save(order);
        return orderMapper.toDto(updatedOrder);
    }
}