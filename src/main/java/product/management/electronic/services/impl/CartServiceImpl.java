package product.management.electronic.services.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import product.management.electronic.dto.Cart.CartDto;
import product.management.electronic.dto.Cart.CartItemAddDto;
import product.management.electronic.entities.Cart;
import product.management.electronic.entities.CartItem;
import product.management.electronic.entities.Product;
import product.management.electronic.entities.User;
import product.management.electronic.exceptions.ResourceNotFoundException;
import product.management.electronic.mapper.CartMapper;
import product.management.electronic.repository.CartRepository;
import product.management.electronic.services.CartService;
import product.management.electronic.services.ProductService;
import product.management.electronic.services.UserService;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private final UserService userService;
    private final CartRepository cartRepository;
    private final ProductService productService;
    private final CartMapper cartMapper;

    @Transactional
    @Override
    public CartDto addToCart(CartItemAddDto request) {
        User user = userService.getUserId(request.getUserId());
        Cart cart = cartRepository.findByUsers(user).orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setUsers(user);
            return cartRepository.save(newCart);
        });
        Optional<CartItem> existingItem = cart.getItems().stream().filter(item -> item.getProduct().getId().equals(request.getProductId())).findFirst();
        Product product = productService.getProductById(request.getProductId());
        if (existingItem.isPresent()) {
            CartItem cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
            cartItem.setTotalPrice(cartItem.getQuantity() * cartItem.getUnitPrice());
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setNameProduct(product.getName());
            newItem.setThumbnail(product.getThumbnail());
            newItem.setQuantity(request.getQuantity());
            BigDecimal unitPrice = product.getPrice();
            BigDecimal quantity = new BigDecimal(request.getQuantity());
            BigDecimal totalPriceBigDecimal = unitPrice.multiply(quantity);
            double totalPrice = totalPriceBigDecimal.doubleValue();
            newItem.setUnitPrice(unitPrice.doubleValue());
            newItem.setTotalPrice(totalPrice);
            cart.getItems().add(newItem);
        }
        return cartMapper.toCartDTO(cartRepository.save(cart));
    }

    @Override
    public CartDto getCartByUserId(UUID userId) {
        Cart cart = cartRepository.findByUsers(userService.getUserId(userId)).orElseThrow(() -> new ResourceNotFoundException("Cart not found"));
        return cartMapper.toCartDTO(cart);
    }
}
