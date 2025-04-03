package product.management.electronic.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.Cart.CartDto;
import product.management.electronic.dto.Cart.UpdateCartDto;
import product.management.electronic.services.CartService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/carts")
public class CartController {
    private final CartService cartService;
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }
    @PutMapping("/{cartId}")
    public ResponseEntity<CartDto> updateCart(
            @PathVariable UUID cartId,
            @RequestBody List<UpdateCartDto> cartItemRequests) {
        CartDto updatedCart = cartService.updateCart(cartId, cartItemRequests);
        return ResponseEntity.ok(updatedCart);
    }
}