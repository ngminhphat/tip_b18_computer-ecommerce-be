package product.management.electronic.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import product.management.electronic.dto.Cart.CartDto;
import product.management.electronic.dto.Cart.CartItemAddDto;
import product.management.electronic.dto.Cart.UpdateCartDto;
import product.management.electronic.services.CartService;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/carts")
public class CartController {
    private final CartService cartService;

    @PreAuthorize("isAuthenticated()")
    @PostMapping("/add")
    public ResponseEntity<CartDto> addCart(@RequestBody CartItemAddDto request) {
        return ResponseEntity.ok(cartService.addToCart(request));
    }
    @PutMapping("/{cartId}")
    public ResponseEntity<CartDto> updateCart(
            @PathVariable UUID cartId,
            @RequestBody List<UpdateCartDto> cartItemRequests) {
        CartDto updatedCart = cartService.updateCart(cartId, cartItemRequests);
        return ResponseEntity.ok(updatedCart);
    }
}
