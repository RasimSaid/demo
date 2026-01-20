package com.example.demo.controller;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Kullanıcı oluşturma (REST)
    @PostMapping
    public User createUser(@RequestBody CreateUserRequest req) {
        return userService.createUser(req);
    }

    // Kullanıcı login endpoint (REST)
    @PostMapping("/login")
    public String login(@RequestBody CreateUserRequest req) {
        boolean success = userService.authenticate(req.getEmail(), req.getPassword());
        return success ? "Login successful" : "Invalid credentials";
    }

    // Tüm kullanıcıları listeleme (REST)
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}
