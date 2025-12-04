package com.example.userservice.controller;

import com.example.userservice.dto.EditProfileRequest;
import com.example.userservice.model.User;
import com.example.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return userService.findById(id);
    }

    @PutMapping("/{id}/edit")
    public User editProfile(@PathVariable Long id,
                            @RequestBody EditProfileRequest request) {
        return userService.editProfile(id, request);
    }

    @PutMapping("/{id}/ban")
    public void banUser(@PathVariable Long id) {
        userService.banUser(id);
    }

    @PutMapping("/{id}/unban")
    public void unbanUser(@PathVariable Long id) {
        userService.unbanUser(id);
    }

    @PutMapping("/{id}/reservations/increment")
    public void increment(@PathVariable Long id) {
        userService.incrementReservationCount(id);
    }

    @PutMapping("/{id}/reservations/decrement")
    public void decrement(@PathVariable Long id) {
        userService.decrementReservationCount(id);
    }

}
