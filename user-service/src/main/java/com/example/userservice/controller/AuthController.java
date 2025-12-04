package com.example.userservice.controller;

import com.example.userservice.dto.*;
import com.example.userservice.model.User;
import com.example.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register-client")
    public User registerClient(@RequestBody RegisterClientRequest request) {
        return userService.registerClient(request);
    }

    @PostMapping("/register-manager")
    public User registerManager(@RequestBody RegisterManagerRequest request) {
        return userService.registerManager(request);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        String token = userService.login(request);
        User user = userService.findByEmail(request.getEmail());

        return new LoginResponse(token, user.getRole().name(), user.getId());
    }
}
