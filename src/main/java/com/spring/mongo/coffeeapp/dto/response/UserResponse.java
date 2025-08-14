package com.spring.mongo.coffeeapp.dto.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UserResponse {
    private String id;
    private String email;
    private String firstName;
    private String lastName;
    private LocalDate createdAt;
}
