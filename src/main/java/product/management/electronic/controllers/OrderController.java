package product.management.electronic.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import product.management.electronic.dto.Order.OrderCreateDto;
import product.management.electronic.dto.Order.OrderCreateRequestDto;
import product.management.electronic.dto.Order.OrderResponseDto;
import product.management.electronic.dto.User.UserDto;
import product.management.electronic.entities.Order;
import product.management.electronic.entities.User;
import product.management.electronic.mapper.OrderMapper;
import product.management.electronic.services.OrderService;
import product.management.electronic.services.UserService;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final OrderMapper orderMapper;
    private final UserService userService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/create")
    public ResponseEntity<OrderResponseDto> createOrder(@RequestBody OrderCreateRequestDto orderCreateDto, Authentication authentication) {
        String username = authentication.getName();
        UserDto user = userService.findByUsername(username);
        OrderResponseDto responseDto = orderService.createOrderFromCart(orderCreateDto,user.getId());
        return ResponseEntity.ok(responseDto);
    }
}
