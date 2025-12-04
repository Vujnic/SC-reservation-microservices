package com.example.userservice.service;

import com.example.userservice.dto.*;
import com.example.userservice.model.User;

public interface UserService {

    User registerClient(RegisterClientRequest request);

    User registerManager(RegisterManagerRequest request);

    String login(LoginRequest request);

    User editProfile(Long userId, EditProfileRequest request);

    User findById(Long id);

    User findByEmail(String email);

    void activateUser(String email);

    void banUser(Long userId);

    void unbanUser(Long userId);

    void incrementReservationCount(Long id);

    void decrementReservationCount(Long id);
}
