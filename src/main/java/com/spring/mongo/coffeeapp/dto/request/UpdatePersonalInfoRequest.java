package com.spring.mongo.coffeeapp.dto.request;

import lombok.Data;

@Data
public class UpdatePersonalInfoRequest {
    private String firstName;
    private String lastName;
    private String email;
}