package product.management.electronic.services;

import product.management.electronic.dto.Cart.CartDto;
import product.management.electronic.dto.Cart.UpdateCartDto;

import java.util.List;
import java.util.UUID;

public interface CartService {
    CartDto updateCart(UUID cartId, List<UpdateCartDto> cartItemRequests);
}