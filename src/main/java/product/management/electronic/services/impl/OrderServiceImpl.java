package product.management.electronic.services.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import product.management.electronic.dto.Order.OrderCreateRequestDto;
import product.management.electronic.dto.Order.OrderResponseDto;
import product.management.electronic.entities.*;
import product.management.electronic.enums.OrderStatus;
import product.management.electronic.enums.PaymentStatus;
import product.management.electronic.exceptions.ResourceNotFoundException;
import product.management.electronic.mapper.OrderMapper;
import product.management.electronic.repository.CartRepository;
import product.management.electronic.repository.OrderRepository;
import product.management.electronic.services.CartItemService;
import product.management.electronic.services.CartService;
import product.management.electronic.services.OrderService;
import product.management.electronic.services.UserService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static product.management.electronic.constants.MessageConstant.CART_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final CartItemService cartItemService;
    private final CartService cartService;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Override
    public OrderResponseDto createOrderFromCart(OrderCreateRequestDto dto, UUID userId) {
        Cart cart = cartService.findUser(userId);
        if(cart == null) throw new ResourceNotFoundException(CART_NOT_FOUND + userId);
        List<CartItem> cartItems = cartItemService.findAllByIdIn(dto.getCartItemIds());
        if (cartItems.isEmpty()) {
            throw new ResourceNotFoundException("Cart is empty!");
        }
        Order order = new Order();
        order.setUsers(cart.getUsers());
        order.setShippingAddress(dto.getShippingAddress());
        order.setNote(dto.getNote());
        order.setOrderStatus(OrderStatus.PENDING);
        order.setPaymentStatus(PaymentStatus.UNPAID);

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(cartItem.getProduct());
            orderItem.setProductName(cartItem.getProduct().getName());
            orderItem.setThumbnail(cartItem.getThumbnail());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setUnitPrice(cartItem.getProduct().getPrice());
            orderItem.setTotalPrice(cartItem.getTotalPrice());
            orderItem.setOrder(order);
            orderItems.add(orderItem);
        }
        order.setOrderDetails(orderItems);
        orderRepository.save(order);
        cartItemService.deleteAll(cartItems);
        return orderMapper.toDto(order);
    }
}