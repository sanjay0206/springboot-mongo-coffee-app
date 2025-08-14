package com.spring.mongo.coffeeapp.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Document(collection = "orders")
public class Order {
    @Id
    private String id;
    private String orderNumber;
    private String userId;
    private List<Product> items;
    private double total;
    private String status;
    private String email;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime datePlaced;

    public Order(String orderNumber, String userId, List<Product> items, double total,
                 String status, String email, LocalDateTime datePlaced) {
        this.orderNumber = orderNumber;
        this.userId = userId;
        this.items = items;
        this.total = total;
        this.status = status;
        this.email = email;
        this.datePlaced = datePlaced;
    }
}
