package com.spring.mongo.coffeeapp.repository;


import com.spring.mongo.coffeeapp.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository<Product, String> {
}
