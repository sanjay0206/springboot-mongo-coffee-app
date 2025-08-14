package com.spring.mongo.coffeeapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "products")
public class Product {
    @Id
    private String id;
    private int productId;
    private String name;
    private String description;
    private double price;
    private String region;
    private int weight;
    private List<String> flavorProfile;
    private List<String> grindOption;
    private int roastLevel;
    private String imageUrl;
    private int quantity;
    private Stock stock;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Product(int productId, String name, String description, double price,
                   String region, int weight, List<String> flavorProfile, List<String> grindOption,
                   int roastLevel, String imageUrl, int quantity, Stock stock,
                   LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.region = region;
        this.weight = weight;
        this.flavorProfile = flavorProfile;
        this.grindOption = grindOption;
        this.roastLevel = roastLevel;
        this.imageUrl = imageUrl;
        this.quantity = quantity;
        this.stock = stock;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
