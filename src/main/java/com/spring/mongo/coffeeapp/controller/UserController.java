package com.spring.mongo.coffeeapp.controller;

import com.spring.mongo.coffeeapp.dto.request.ChangePasswordRequest;
import com.spring.mongo.coffeeapp.dto.request.UpdatePersonalInfoRequest;
import com.spring.mongo.coffeeapp.model.User;
import com.spring.mongo.coffeeapp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
//@CrossOrigin(originPatterns = "http://localhost:5173")
public class UserController {

    private final UserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable String userId) {
        User user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/personal-info/{userId}")
    public ResponseEntity<User> updatePersonalInformation(@RequestBody UpdatePersonalInfoRequest request,
                                                          @PathVariable String userId) {
        User updatedUser = userService.updatePersonalInformation(request, userId);
        return ResponseEntity.ok(updatedUser);
    }

    @PutMapping("/change-password/{userId}")
    public ResponseEntity<User> changePassword(@RequestBody ChangePasswordRequest request,
                                               @PathVariable String userId) {
        User updatedUser = userService.changePassword(request, userId);
        return ResponseEntity.ok(updatedUser);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}