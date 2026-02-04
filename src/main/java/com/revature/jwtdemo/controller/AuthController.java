package com.revature.jwtdemo.controller;

import com.revature.jwtdemo.model.User;
import com.revature.jwtdemo.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    // Dependency Injection
    public AuthController(UserService userService) {
        this.userService = userService;
    }

    //User registration
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        userService.register(user);
        return "User registered successfully";
    }
}
