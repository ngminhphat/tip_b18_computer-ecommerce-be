package product.management.electronic.Mapper;

import product.management.electronic.Dto.OrderDto.OrderDto;
import product.management.electronic.Entity.Order;

public class OrderMapper {
    public static OrderDto toDTO(Order order){
        return new OrderDto(
                order.getId(),
                order.getUser_id() != null ? order.getUser_id():null,
                order.getOrder_number(),
                order.getStatus(),
                order.getTotal_amount(),
                order.getPayment_method(),
                order.getPayment_status(),
                order.getShipping_address(),
                order.getPhoneNumber(),
                order.getNotes(),
                order.getCreated_at(),
                order.getUpdated_at()
        );
    }
}
