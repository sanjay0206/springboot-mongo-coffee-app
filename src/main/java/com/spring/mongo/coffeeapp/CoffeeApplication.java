package com.spring.mongo.coffeeapp;

import com.spring.mongo.coffeeapp.model.Order;
import com.spring.mongo.coffeeapp.model.Product;
import com.spring.mongo.coffeeapp.model.Stock;
import com.spring.mongo.coffeeapp.model.User;
import com.spring.mongo.coffeeapp.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.convert.DefaultMongoTypeMapper;
import org.springframework.data.mongodb.core.convert.MappingMongoConverter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;

@SpringBootApplication
public class CoffeeApplication {

    public static void main(String[] args) {
        SpringApplication.run(CoffeeApplication.class, args);
    }

    @Bean
    public MongoTemplate mongoTemplate(MongoDatabaseFactory databaseFactory,
                                       MappingMongoConverter converter) {
        converter.setTypeMapper(new DefaultMongoTypeMapper(null));
        return new MongoTemplate(databaseFactory, converter);
    }

    @Bean
    CommandLineRunner commandLineRunner(CartRepository cartRepository,
                                        OrderRepository orderRepository,
                                        ProductRepository productRepository,
                                        UserRepository userRepository,
                                        WishlistRepository wishlistRepository) {
        return args -> {
            cartRepository.deleteAll();
            orderRepository.deleteAll();
            productRepository.deleteAll();
            userRepository.deleteAll();
            wishlistRepository.deleteAll();

            // Sample Products
            Product product1 = new Product(1, "Signature Blend", "A rich, full-bodied coffee with notes of dark chocolate and black cherry. Grown on the slopes of a mist-covered mountain in Central America.", 12.99, "Central America", 500, Arrays.asList("Dark Chocolate", "Black Cherry"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 3, "https://iili.io/H8Y78Qt.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product2 = new Product(2, "Golden Sunrise", "A smooth and bright coffee with a citrusy kick. Sourced from the rolling hills of Africa.", 10.99, "Africa", 500, Collections.singletonList("Citrus"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 2, "https://iili.io/H8Y7WEg.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product3 = new Product(3, "Rainforest Rhapsody", "An earthy and complex coffee with notes of toasted nuts and caramel. Sustainably grown in the rainforests of South America.", 14.99, "South America", 500, Collections.singletonList("Citrus"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 2, "https://iili.io/H8Y7kTN.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product4 = new Product(4, "Harvest Moon", "A smooth and earthy blend with notes of cocoa and hazelnut.", 9.99, "Central America", 500, Arrays.asList("Cocoa", "Hazelnut"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 3, "https://iili.io/H8Y7X4a.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product5 = new Product(5, "Wildfire", "A bold and smoky blend with notes of dark chocolate and molasses.", 12.99, "Africa", 500, Arrays.asList("Dark Chocolate", "Molasses"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 5, "https://iili.io/H8Y7r4s.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product6 = new Product(6, "Walnut Wonder", "A smooth and nutty coffee from the slopes of South America.", 9.99, "South America", 500, Arrays.asList("Nutty", "Smooth"), Arrays.asList("Whole bean", "Cafetiere", "Filter", "Espresso"), 3, "https://iili.io/H8Y7gGn.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product7 = new Product(7, "Breezy Beans", "This coffee blend is made from beans sourced from Honduras and Costa Rica. It is a light roast coffee with a bright and citrusy flavor profile. It is perfect for pour-over and drip coffee brewing methods.", 11.99, "Central America", 500, Collections.singletonList("Citrusy"), Arrays.asList("Whole bean", "Filter"), 1, "https://iili.io/H8Y7lpV.webp", 0, Stock.OUT_OF_STOCK, LocalDateTime.now(), null);
            Product product8 = new Product(8, "Indo-Viet Roast", "This coffee blend is made from beans sourced from Indonesia and Vietnam. It is a medium-dark roast coffee with a spicy and earthy flavor profile, with notes of cinnamon and clove. It is perfect for drip and French press brewing methods.", 13.99, "Asia Pacific", 500, Arrays.asList("Spicy", "Earthy", "Cinnamon", "Clove"), Arrays.asList("Whole bean", "Filter", "French press"), 4, "https://iili.io/H8Y7wYv.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product9 = new Product(9, "Ethiopian Yirgacheffe", "A light and fruity coffee with notes of blueberry and citrus. Grown in the highlands of Ethiopia, this coffee is sure to brighten up your morning.", 12.99, "Africa", 500, Arrays.asList("Blueberry", "Citrus"), Arrays.asList("Whole bean", "Cafetiere", "Filter", "Espresso"), 2, "https://iili.io/H8Y7VCF.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product10 = new Product(10, "Lazy Days", "A medium-bodied coffee with a sweet and nutty flavor. Grown in the lush regions of Brazil, this coffee is perfect for a lazy afternoon.", 9.99, "South America", 500, Arrays.asList("Hazelnut", "Chocolate", "Caramel"), Arrays.asList("Whole bean", "Cafetiere", "Filter", "Espresso"), 3, "https://iili.io/H8Y7NvR.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product11 = new Product(11, "Andean Almond", "A smooth and mellow coffee from the mountains of South America, with hints of almond and toffee.", 10.99, "South America", 500, Arrays.asList("Almond", "Toffee"), Arrays.asList("Whole Bean", "Cafetiere", "Filter"), 3, "https://iili.io/H8Y5Sgj.webp", 0, Stock.OUT_OF_STOCK, LocalDateTime.now(), null);
            Product product12 = new Product(12, "Savanna Noir", "A bold and rich coffee from the African savanna, with notes of dark chocolate and blackcurrant.", 12.99, "Africa", 500, Arrays.asList("Dark Chocolate", "Blackcurrant"), Arrays.asList("Whole Bean", "Filter", "Espresso"), 4, "https://iili.io/H8Y7vjI.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product13 = new Product(13, "Coconut Kiss", "A light and refreshing coffee from the shores of the Asia Pacific, with a subtle coconut flavor.", 9.99, "Asia Pacific", 500, Collections.singletonList("Coconut"), Arrays.asList("Whole Bean", "Filter"), 2, "https://iili.io/H8Y7GQ1.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product14 = new Product(14, "Arabian Nights", "A bold and spicy coffee from the Middle East, with notes of cardamom and cinnamon.", 13.99, "Middle East", 500, Arrays.asList("Cardamom", "Cinnamon"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 4, "https://iili.io/H8Y7ckQ.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product15 = new Product(15, "Midnight Mocha", "Indulge in the rich, velvety flavors of this decadent mocha blend. Dark chocolate and espresso notes are combined with a touch of vanilla for a luxurious coffee experience.", 14.99, "South America", 500, Arrays.asList("Dark Chocolate", "Espresso", "Vanilla"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 4, "https://iili.io/H8Y7Opp.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product16 = new Product(16, "Himalayan Heights", "Grown on the steep slopes of the Himalayan Mountains, this coffee is known for its bright acidity and delicate floral notes. This light roast is perfect for those who prefer a more delicate flavor profile.", 12.99, "Asia Pacific", 500, Arrays.asList("Floral", "Citrus", "Honey"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Pour Over"), 1, "https://iili.io/H8Y7j3J.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product17 = new Product(17, "Sumatra Blend", "Get your day started with the bold and earthy flavors of Sumatra. Grown on the lush tropical slopes of the Gayo Highlands, this coffee is known for its full body, low acidity, and notes of dark chocolate and smoke.", 8.99, "Asia Pacific", 500, Arrays.asList("Dark Chocolate", "Smoke"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 5, "https://iili.io/H8Y7UCX.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product18 = new Product(18, "Bali Bliss", "Escape to the tropical paradise of Bali with this smooth and mellow blend. Grown on small family farms, this coffee is shade-grown and hand-picked for a rich and nuanced flavor profile. Notes of milk chocolate, hazelnut, and a hint of tropical fruit.", 11.99, "Asia Pacific", 500, Arrays.asList("Milk Chocolate", "Hazelnut", "Tropical Fruit"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 3, "https://iili.io/H8Y71TB.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product19 = new Product(19, "Central Perk", "A medium roast coffee with a smooth, nutty flavor and a hint of caramel. Inspired by your favorite coffee shop!", 9.99, "Central America", 500, Arrays.asList("Nutty", "Caramel"), Arrays.asList("Whole bean", "Cafetiere", "Filter", "Espresso"), 3, "https://iili.io/H8Y7aYx.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);
            Product product20 = new Product(20, "Chilean Charm", "This coffee boasts a smooth and balanced flavor, with notes of red fruit, caramel, and a hint of vanilla. Grown in the volcanic soil of Chile.", 13.99, "South America", 500, Arrays.asList("Red Fruit", "Caramel", "Vanilla"), Arrays.asList("Whole Bean", "Cafetiere", "Filter", "Espresso"), 2, "http://localhost:5173/images/H8Y7EhP.webp", 5, Stock.IN_STOCK, LocalDateTime.now(), null);

            // Saving products to the repository
            productRepository.saveAll(Arrays.asList(product1, product2, product3, product4, product5, product6, product7, product8, product9, product10,
                    product11, product12, product13, product14, product15, product16, product17, product18, product19, product20));

            // Sample User
            User user1 = new User("John", "Doe", "john.doe@example.com", "john@123", LocalDate.now());
            User user2 = new User("Peter", "Parker", "peter.parker@example.com", "peter@123", LocalDate.now());
            userRepository.saveAll(Arrays.asList(user1, user2));


            // Sample Order
            Order order = new Order("#2428976161371", user1.getId(), Collections.singletonList(product1), 36.97, "Paid", user1.getEmail(), LocalDateTime.now());
            orderRepository.save(order);
        };
    }
}
