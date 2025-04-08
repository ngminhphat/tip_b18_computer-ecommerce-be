package product.management.electronic.services;

import product.management.electronic.dto.Cart.CartDto;
import product.management.electronic.dto.Cart.CartItemAddDto;
import product.management.electronic.entities.User;

import java.util.UUID;

public interface CartService {
    public CartDto addToCart(CartItemAddDto request);
    public CartDto getCartByUserId(UUID userId);
}
