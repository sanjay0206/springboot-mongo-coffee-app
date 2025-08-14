package com.spring.mongo.coffeeapp.service;

import com.spring.mongo.coffeeapp.dto.response.OrderStatsResponse;
import com.spring.mongo.coffeeapp.model.Order;
import com.spring.mongo.coffeeapp.model.Product;
import com.spring.mongo.coffeeapp.model.Stock;
import com.spring.mongo.coffeeapp.repository.OrderRepository;
import com.spring.mongo.coffeeapp.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    @Autowired
    private final OrderRepository orderRepository;

    @Autowired
    private final ProductRepository productRepository;

    @Autowired
    private final MongoTemplate mongoTemplate;

    public Order createOrder(Order order) {
        for (Product item : order.getItems()) {
            Product product = productRepository.findById(item.getId())
                    .orElseThrow(() -> new IllegalStateException("Product with id: " + item.getProductId() + " not found"));

            if (product.getQuantity() < item.getQuantity()) {
                throw new IllegalStateException("Not enough stock for product with id: " + item.getProductId());
            }

            product.setQuantity(product.getQuantity() - item.getQuantity());

            if (product.getQuantity() <= 0) {
                product.setStock(Stock.OUT_OF_STOCK);
            }
            productRepository.save(product);
        }

        String orderNumber = UUID.randomUUID().toString().replaceAll("-", "").substring(0, 10);
        order.setOrderNumber(orderNumber);
        order.setDatePlaced(LocalDateTime.now());
        return orderRepository.save(order);
    }

    public List<Order> getOrdersByUserId(String userId) {
        return orderRepository.findByUserId(userId);
    }

    public Page<Order> getOrders(String searchTerm, Pageable pageable) {

        Query query = new Query();

        // Search condition (orderNumber OR email OR status OR datePlaced)
        if (searchTerm != null && !searchTerm.isEmpty()) {
            Criteria searchCriteria = new Criteria().orOperator(
                    Criteria.where("orderNumber").regex(searchTerm, "i"),
                    Criteria.where("email").regex(searchTerm, "i"),
                    Criteria.where("status").regex(searchTerm, "i"),
                    Criteria.where("datePlaced").regex(searchTerm, "i")
            );
            query.addCriteria(searchCriteria);
        }

        // Get total count for pagination
        long totalCount = mongoTemplate.count(query, Order.class);

        // Apply pagination
        query.with(pageable);

        // Execute query
        List<Order> orders = mongoTemplate.find(query, Order.class);

        return new PageImpl<>(orders, pageable, totalCount);
    }

    public OrderStatsResponse getOrderStatistics() {

        List<Order> orders = orderRepository.findAll();
        long totalOrders = orders.size();
        double totalSales = orders.stream()
                .mapToDouble(Order::getTotal)
                .sum();
        double averageOrderValue = totalOrders > 0 ? totalSales / totalOrders : 0;
        double productsPerOrder = totalOrders > 0 ?
                orders.stream()
                        .mapToInt(order -> order.getItems().size())
                        .average()
                        .orElse(0)
                : 0;

        OrderStatsResponse orderStatsResponse = new OrderStatsResponse();
        orderStatsResponse.setTotalOrders(totalOrders);
        orderStatsResponse.setTotalSales(totalSales);
        orderStatsResponse.setAverageOrderValue(averageOrderValue);
        orderStatsResponse.setProductsPerOrder(productsPerOrder);

        return orderStatsResponse;
    }
}
