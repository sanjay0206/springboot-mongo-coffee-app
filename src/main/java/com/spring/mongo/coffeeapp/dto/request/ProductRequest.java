package com.spring.mongo.coffeeapp.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class ProductRequest {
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
    private String stock; // "IN_STOCK" or "OUT_OF_STOCK"
}