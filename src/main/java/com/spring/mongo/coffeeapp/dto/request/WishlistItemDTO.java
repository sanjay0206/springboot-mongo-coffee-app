package com.spring.mongo.coffeeapp.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WishlistItemDTO {
    private String productId;
    private String productName;
    private BigDecimal price;
    private String imageUrl;
    private List<String> flavorProfile;
    private int roastLevel;
}
