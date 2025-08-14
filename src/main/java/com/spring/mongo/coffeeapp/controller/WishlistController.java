package com.spring.mongo.coffeeapp.controller;

import com.spring.mongo.coffeeapp.dto.request.WishlistItemDTO;
import com.spring.mongo.coffeeapp.model.Wishlist;
import com.spring.mongo.coffeeapp.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/wishlists")
@RequiredArgsConstructor
//@CrossOrigin(originPatterns = "http://localhost:5173")
public class WishlistController {

    private final WishlistService wishlistService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<Wishlist> getWishlistByUserId(@PathVariable String userId) {
        Wishlist wishlist = wishlistService.getWishlistByUserId(userId);
        if (wishlist == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(wishlist);
    }

    @PostMapping("/add/{userId}")
    public ResponseEntity<Wishlist> addToWishlist(
            @PathVariable String userId,
            @RequestBody WishlistItemDTO wishlistItemDTO) {

        Wishlist wishlist = wishlistService.addToWishlist(userId, wishlistItemDTO);
        return ResponseEntity.ok(wishlist);
    }

    @PutMapping("/{wishlistId}")
    public ResponseEntity<Wishlist> updateWishlist(
            @PathVariable String wishlistId,
            @RequestBody Wishlist updatedWishlist) {

        Optional<Wishlist> result = wishlistService.updateWishlist(wishlistId, updatedWishlist);
        return result.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
