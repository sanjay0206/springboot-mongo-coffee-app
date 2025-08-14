package com.spring.mongo.coffeeapp.service;

import com.spring.mongo.coffeeapp.dto.request.ChangePasswordRequest;
import com.spring.mongo.coffeeapp.dto.request.UpdatePersonalInfoRequest;
import com.spring.mongo.coffeeapp.model.User;
import com.spring.mongo.coffeeapp.repository.CartRepository;
import com.spring.mongo.coffeeapp.repository.UserRepository;
import com.spring.mongo.coffeeapp.repository.WishlistRepository;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    @Autowired
    private final UserRepository userRepository;

    @Autowired
    private final CartRepository cartRepository;

    @Autowired
    private final WishlistRepository wishlistRepository;

    @Autowired
    private final MongoTemplate mongoTemplate;

    public User getUserById(String userId) {
        return userRepository.findById(userId).orElse(null);
    }

    public void deleteUser(String userId) {
        userRepository.deleteById(userId);
        cartRepository.findByUserId(userId).ifPresent(cartRepository::delete);
        wishlistRepository.findByUserId(userId).ifPresent(wishlistRepository::delete);
    }

    public User changePassword(ChangePasswordRequest request, String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalStateException("User with id " + userId + " not found."));

        if (!user.getPassword().equals(request.getCurrentPassword())) {
            throw new IllegalStateException("Current password is incorrect.");
        }

        if (user.getPassword().equals(request.getNewPassword())) {
            throw new IllegalStateException("New password must be different from current password.");
        }

        user.setPassword(request.getNewPassword());
        return userRepository.save(user);
    }

    public User updatePersonalInformation(UpdatePersonalInfoRequest request, String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalStateException("User with id " + userId + " not found."));

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());

        return userRepository.save(user);
    }

    public Page<User> getUsers(String searchTerm, Pageable pageable) {

        Query query = new Query();

        // Search condition (_id OR email OR firstName OR lastName OR status OR datePlaced)
        if (searchTerm != null && !searchTerm.isEmpty()) {
            List<Criteria> criteriaList = new ArrayList<>();

            if (ObjectId.isValid(searchTerm)) {
                criteriaList.add(Criteria.where("_id").is(new ObjectId(searchTerm)));
            }

            // Other fields use regex
            criteriaList.add(Criteria.where("email").regex(searchTerm, "i"));
            criteriaList.add(Criteria.where("firstName").regex(searchTerm, "i"));
            criteriaList.add(Criteria.where("lastName").regex(searchTerm, "i"));
            criteriaList.add(Criteria.where("status").regex(searchTerm, "i"));
            criteriaList.add(Criteria.where("datePlaced").regex(searchTerm, "i"));

            query.addCriteria(new Criteria().orOperator(criteriaList.toArray(new Criteria[0])));
        }

        // Get total count for pagination
        long totalCount = mongoTemplate.count(query, User.class);

        // Apply pagination
        query.with(pageable);

        // Execute query
        List<User> users = mongoTemplate.find(query, User.class);

        return new PageImpl<>(users, pageable, totalCount);
    }
}
