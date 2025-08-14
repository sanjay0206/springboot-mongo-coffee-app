package com.spring.mongo.coffeeapp.controller;

import com.spring.mongo.coffeeapp.model.Product;
import com.spring.mongo.coffeeapp.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
//@CrossOrigin(originPatterns = "http://localhost:5173")
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{productId}")
    public ResponseEntity<Product> getProductById(@PathVariable String productId) {
        Product product = productService.getProductById(productId);
        return ResponseEntity.ok(product);
    }

    @GetMapping
    public ResponseEntity<Page<Product>> getAllProducts(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false, name = "flavour") List<String> flavours,
            @RequestParam(required = false, name = "roastLevel") List<String> roastLevels,
            @RequestParam(required = false, name = "grindOption") List<String> grindOptions,
            @RequestParam(required = false, name = "region") List<String> regions) {

        Pageable pageable = PageRequest.of(page - 1, size);
        Page<Product> products = productService.getProducts(search, flavours, roastLevels, grindOptions, regions, pageable);
        return ResponseEntity.ok(products);
    }
}