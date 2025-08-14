package com.spring.mongo.coffeeapp.service;

import com.spring.mongo.coffeeapp.dto.request.WishlistItemDTO;
import com.spring.mongo.coffeeapp.model.Wishlist;
import com.spring.mongo.coffeeapp.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WishlistService {

    private final WishlistRepository wishlistRepository;

    public Wishlist getWishlistByUserId(String userId) {
        return wishlistRepository.findByUserId(userId)
                .orElse(null);
    }

    public Wishlist addToWishlist(String userId, WishlistItemDTO wishlistItemDTO) {
        Wishlist wishlist = wishlistRepository.findByUserId(userId)
                .orElseGet(() -> new Wishlist(userId, new ArrayList<>()));

        boolean productExists = wishlist.getItems().stream()
                .anyMatch(p -> p.getProductId().equals(wishlistItemDTO.getProductId()));

        if (!productExists) {
            wishlist.getItems().add(wishlistItemDTO);
        }

        return wishlistRepository.save(wishlist);
    }

    public Optional<Wishlist> updateWishlist(String wishlistId, Wishlist updatedWishlist) {
        Optional<Wishlist> existingWishlist = wishlistRepository.findById(wishlistId);

        if (existingWishlist.isPresent()) {
            updatedWishlist.setId(wishlistId);
            return Optional.of(wishlistRepository.save(updatedWishlist));
        }

        return Optional.empty();
    }
}
