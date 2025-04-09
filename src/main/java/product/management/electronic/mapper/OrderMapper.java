package product.management.electronic.mapper;

import org.springframework.stereotype.Component;
import product.management.electronic.dto.Order.OrderItemDto;
import product.management.electronic.dto.Order.OrderResponseDto;
import product.management.electronic.entities.Order;
import product.management.electronic.entities.OrderItem;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderMapper {
    public static OrderResponseDto toDto(Order order){
        OrderResponseDto dto = new OrderResponseDto();
        dto.setOrderId(order.getId());
        dto.setUserEmail(order.getUsers().getEmail());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setOrderStatus(order.getOrderStatus());
        dto.setPaymentStatus(order.getPaymentStatus());
        dto.setShippingAddress(order.getShippingAddress());
        dto.setNote(order.getNote());

        List<OrderItemDto> itemDtos = order.getOrderDetails().stream()
                .map(OrderMapper::toItemDto)
                .collect(Collectors.toList());
        dto.setItems(itemDtos);
        dto.setTotalAmount(calculateTotalAmount(itemDtos));
        return dto;
    }
    private static OrderItemDto toItemDto(OrderItem item) {
        OrderItemDto dto = new OrderItemDto();
        dto.setProductId(item.getProduct().getId());
        dto.setProductName(item.getProductName());
        dto.setThumbnail(item.getThumbnail());
        dto.setQuantity(item.getQuantity());
        dto.setUnitPrice(item.getUnitPrice());
        dto.setTotalPrice(item.getTotalPrice());
        return dto;
    }
    private static double calculateTotalAmount(List<OrderItemDto> items) {
        return items.stream()
                .mapToDouble(OrderItemDto::getTotalPrice)
                .sum();
    }
}
