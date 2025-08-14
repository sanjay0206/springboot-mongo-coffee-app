package com.spring.mongo.coffeeapp.model;

import com.spring.mongo.coffeeapp.dto.request.WishlistItemDTO;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@Document(collection = "wishlists")
public class Wishlist {
    @Id
    private String id;
    private String userId;
    private List<WishlistItemDTO> items;

    public Wishlist(String userId, List<WishlistItemDTO> items) {
        this.userId = userId;
        this.items = items;
    }
}


