package com.spring.mongo.coffeeapp.controller;

import com.spring.mongo.coffeeapp.dto.request.ProductRequest;
import com.spring.mongo.coffeeapp.dto.response.OrderStatsResponse;
import com.spring.mongo.coffeeapp.model.Order;
import com.spring.mongo.coffeeapp.model.Product;
import com.spring.mongo.coffeeapp.model.User;
import com.spring.mongo.coffeeapp.service.OrderService;
import com.spring.mongo.coffeeapp.service.ProductService;
import com.spring.mongo.coffeeapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
//@CrossOrigin(originPatterns = "http://localhost:5173")
public class AdminController {

    private final UserService userService;
    private final ProductService productService;
    private final OrderService orderService;

    @GetMapping("/stats")
    public ResponseEntity<OrderStatsResponse> getStats() {
        OrderStatsResponse stats = orderService.getOrderStatistics();
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/users")
    public ResponseEntity<Page<User>> getAllUsers(@RequestParam(value = "searchTerm", defaultValue = "") String searchTerm,
                                                  @RequestParam(value = "page", defaultValue = "1") int page,
                                                  @RequestParam(value = "pageSize", defaultValue = "10") int pageSize) {
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<User> users = userService.getUsers(searchTerm, pageable);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/orders")
    public ResponseEntity<Page<Order>> getAllOrders(@RequestParam(value = "searchTerm", defaultValue = "") String searchTerm,
                                                    @RequestParam(value = "page", defaultValue = "1") int page,
                                                    @RequestParam(value = "pageSize", defaultValue = "10") int pageSize) {
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<Order> orders = orderService.getOrders(searchTerm, pageable);
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/products")
    public ResponseEntity<Page<Product>> findProducts(@RequestParam(value = "searchTerm", defaultValue = "") String searchTerm,
                                                      @RequestParam(value = "page", defaultValue = "1") int page,
                                                      @RequestParam(value = "pageSize", defaultValue = "10") int pageSize) {
        Pageable pageable = PageRequest.of(page - 1, pageSize);
        Page<Product> products = productService.getProducts(searchTerm, null, null, null, null, pageable);
        return ResponseEntity.ok(products);
    }

    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestBody ProductRequest productRequest) {
        Product createdProduct = productService.createProduct(productRequest);
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    @PutMapping("/products/{productId}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable String productId,
            @RequestBody ProductRequest productRequest) {
        Product updatedProduct = productService.updateProduct(productId, productRequest);
        return ResponseEntity.ok(updatedProduct);
    }
}
