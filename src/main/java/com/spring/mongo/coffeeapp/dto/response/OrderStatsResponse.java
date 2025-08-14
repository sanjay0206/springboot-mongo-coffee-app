package com.spring.mongo.coffeeapp.dto.response;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OrderStatsResponse {
    private long totalOrders;
    private double totalSales;
    private double averageOrderValue;
    private double productsPerOrder;
}