package com.example.demo.controller;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Register formunu göster
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("user", new CreateUserRequest());
        return "register";
    }

    // Register formunu gönder
    @PostMapping("/register")
    public String registerSubmit(@ModelAttribute @Valid CreateUserRequest user, Model model) {
        userService.register(user);  // <-- burada sadece CreateUserRequest gönderiyoruz
        model.addAttribute("message", "Registration successful!");
        return "login";
    }

    // Login formunu göster
    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("user", new CreateUserRequest());
        return "login";
    }
}
