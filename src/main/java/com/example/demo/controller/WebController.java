package com.example.demo.controller;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.service.UserService;
import jakarta.validation.Valid; // Validasyon için gerekli
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.Principal;

@Controller
public class WebController {

    private final UserService userService;

    public WebController(UserService userService) {
        this.userService = userService;
    }

    // Login Sayfası
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // templates/login.html dosyasını açar
    }

    // Kayıt Formu
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new CreateUserRequest()); // HTML formundaki th:object="${user}" ile uyumlu olmalı
        return "register";
    }

    // Kayıt İşlemi
    @PostMapping("/register")
    public String register(@ModelAttribute("user") @Valid CreateUserRequest req) {
        userService.register(req);
        return "redirect:/login"; // Kayıt başarılıysa login'e at
    }


    @GetMapping("/user/home")
    public String userHome(Model model, Principal principal) {
        if (principal != null) {
            model.addAttribute("username", principal.getName());
        }
        return "user/home"; // templates/user/home.html dosyasını açar
    }
}