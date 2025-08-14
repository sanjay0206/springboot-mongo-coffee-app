package com.spring.mongo.coffeeapp.service;

import com.spring.mongo.coffeeapp.dto.request.CartItemDTO;
import com.spring.mongo.coffeeapp.model.Cart;
import com.spring.mongo.coffeeapp.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartService {

    @Autowired
    private final CartRepository cartRepository;

    public Cart getCartByUserId(String userId) {
        return cartRepository.findByUserId(userId).orElseGet(() -> {
            Cart newCart = new Cart();
            newCart.setUserId(userId);
            newCart.setLastUpdated(LocalDateTime.now());
            return cartRepository.save(newCart);
        });
    }

    public Cart addItemToCart(String userId, CartItemDTO cartItemDTO) {
        Cart cart = getCartByUserId(userId);

        cart.getItems().stream()
                .filter(i -> i.getProductId().equals(cartItemDTO.getProductId()))
                .findFirst()
                .ifPresentOrElse(
                        existingItem -> existingItem.setQuantity(existingItem.getQuantity() + cartItemDTO.getQuantity()),
                        () -> cart.getItems().add(cartItemDTO)
                );

        cart.setLastUpdated(LocalDateTime.now());
        return cartRepository.save(cart);
    }

    public Cart updateItemQuantity(String userId, String productId, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }
        if (productId == null || productId.isEmpty()) {
            throw new IllegalArgumentException("Product ID cannot be null or empty");
        }

        // Get or create the user's cart
        Cart cart = getCartByUserId(userId);

        // Find the item in the cart
        Optional<CartItemDTO> existingItem = cart.getItems().stream()
                .filter(item -> item.getProductId().equals(productId))
                .findFirst();

        if (existingItem.isEmpty()) {
            throw new IllegalStateException(
                    String.format("Product with ID %s not found in cart for user %s", productId, userId)
            );
        }

        // Update the quantity
        existingItem.get().setQuantity(quantity);

        // Update timestamp
        cart.setLastUpdated(LocalDateTime.now());

        // Save and return the updated cart
        return cartRepository.save(cart);
    }

    public void removeItemFromCart(String userId, String productId) {
        Cart cart = getCartByUserId(userId);
        cart.getItems().removeIf(item -> item.getProductId().equals(productId));
        cart.setLastUpdated(LocalDateTime.now());

        if (cart.getItems().isEmpty()) {
            cartRepository.delete(cart);
            return;  // Return empty response when cart is deleted
        }
        cartRepository.save(cart);
    }
}