package product.management.electronic.controllers;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.Order.OrderResponseDto;
import product.management.electronic.dto.Order.UpdateOrderDto;
import product.management.electronic.response.ApiResponse;
import product.management.electronic.services.OrderService;

import java.util.UUID;

import static product.management.electronic.constants.MessageConstant.ORDER_UPDATED_SUCCESS;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "Update order status and payment status")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    @PutMapping("/{orderId}/status")
    public ResponseEntity<ApiResponse> updateOrderStatus(
            @PathVariable UUID orderId,
            @RequestBody UpdateOrderDto request) {
        OrderResponseDto updatedOrderDto = orderService.updateOrderStatus(orderId, request);
        return ResponseEntity.ok(
                new ApiResponse(HttpStatus.OK.value(), ORDER_UPDATED_SUCCESS, updatedOrderDto)
        );
    }
}
