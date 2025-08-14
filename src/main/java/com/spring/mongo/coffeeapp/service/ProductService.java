package com.spring.mongo.coffeeapp.service;

import com.spring.mongo.coffeeapp.dto.request.ProductRequest;
import com.spring.mongo.coffeeapp.model.Product;
import com.spring.mongo.coffeeapp.model.Stock;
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
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    @Autowired
    private final ProductRepository productRepository;

    @Autowired
    private final MongoTemplate mongoTemplate;

    public Product getProductById(String productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new IllegalStateException("Product with ID " + productId + " not found"));
    }

    public Product createProduct(ProductRequest productRequest) {
        Product product = new Product();

        product.setName(productRequest.getName());
        product.setDescription(productRequest.getDescription());
        product.setPrice(productRequest.getPrice());
        product.setRegion(productRequest.getRegion());
        product.setWeight(productRequest.getWeight());
        product.setFlavorProfile(productRequest.getFlavorProfile());
        product.setGrindOption(productRequest.getGrindOption());
        product.setRoastLevel(productRequest.getRoastLevel());
        product.setImageUrl(productRequest.getImageUrl());
        product.setQuantity(productRequest.getQuantity());
        product.setStock(Stock.valueOf(productRequest.getStock()));

        // Set creation timestamp
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(null);

        return productRepository.save(product);
    }

    public Product updateProduct(String productId, ProductRequest productRequest) {
        Product existingProduct = getProductById(productId);

        // Update all fields from productRequest
        existingProduct.setName(productRequest.getName());
        existingProduct.setDescription(productRequest.getDescription());
        existingProduct.setPrice(productRequest.getPrice());
        existingProduct.setRegion(productRequest.getRegion());
        existingProduct.setWeight(productRequest.getWeight());
        existingProduct.setFlavorProfile(productRequest.getFlavorProfile());
        existingProduct.setGrindOption(productRequest.getGrindOption());
        existingProduct.setRoastLevel(productRequest.getRoastLevel());
        existingProduct.setImageUrl(productRequest.getImageUrl());
        existingProduct.setQuantity(productRequest.getQuantity());
        existingProduct.setStock(Stock.valueOf(productRequest.getStock()));

        // Update timestamp
        existingProduct.setUpdatedAt(LocalDateTime.now());

        return productRepository.save(existingProduct);
    }

    public Page<Product> getProducts(
            String searchTerm,
            List<String> flavours,
            List<String> roastLevels,
            List<String> grindOptions,
            List<String> regions,
            Pageable pageable) {

        Query query = new Query();

        // Search condition (name OR description)
        if (searchTerm != null && !searchTerm.isEmpty()) {
            Criteria searchCriteria = new Criteria().orOperator(
                    Criteria.where("name").regex(searchTerm, "i"),
                    Criteria.where("description").regex(searchTerm, "i")
            );
            query.addCriteria(searchCriteria);
        }

        // Apply filters
        if (flavours != null && !flavours.isEmpty()) {
            List<Pattern> flavourPatterns = flavours.stream()
                    .map(region -> Pattern.compile(Pattern.quote(region), Pattern.CASE_INSENSITIVE))
                    .collect(Collectors.toList());

            query.addCriteria(Criteria.where("flavorProfile").in(flavourPatterns));
        }

        if (roastLevels != null && !roastLevels.isEmpty()) {
            List<Pattern> roastLevelPatterns = roastLevels.stream()
                    .map(region -> Pattern.compile(Pattern.quote(region), Pattern.CASE_INSENSITIVE))
                    .collect(Collectors.toList());

            query.addCriteria(Criteria.where("roastLevel").in(roastLevelPatterns));
        }

        if (grindOptions != null && !grindOptions.isEmpty()) {
            List<Pattern> grindOptionPatterns = grindOptions.stream()
                    .map(region -> Pattern.compile(Pattern.quote(region), Pattern.CASE_INSENSITIVE))
                    .collect(Collectors.toList());

            query.addCriteria(Criteria.where("grindOption").in(grindOptionPatterns));
        }

        if (regions != null && !regions.isEmpty()) {
            List<Pattern> regionPatterns = regions.stream()
                    .map(region -> Pattern.compile(Pattern.quote(region), Pattern.CASE_INSENSITIVE))
                    .collect(Collectors.toList());

            query.addCriteria(Criteria.where("region").in(regionPatterns));
        }

        // Get total count for pagination
        long total = mongoTemplate.count(query, Product.class);

        // Apply pagination
        query.with(pageable);

        // Execute query
        List<Product> products = mongoTemplate.find(query, Product.class);

        return new PageImpl<>(products, pageable, total);
    }
}
