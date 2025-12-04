package com.example.reservationservice.client;

import com.example.reservationservice.dto.UserInfoDTO;
import com.example.reservationservice.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(
        name = "user-service",
        configuration = FeignConfig.class
)
public interface UserClient {

    @GetMapping("/users/{id}")
    UserInfoDTO getUserById(@PathVariable Long id);

    @PutMapping("/users/{id}/reservations/increment")
    void incrementReservationCount(@PathVariable Long id);

    @PutMapping("/users/{id}/reservations/decrement")
    void decrementReservationCount(@PathVariable Long id);
}