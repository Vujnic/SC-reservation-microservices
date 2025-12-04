package com.example.reservationservice.client;

import com.example.reservationservice.dto.NotificationRequest;
import com.example.reservationservice.dto.UserInfoDTO;
import com.example.reservationservice.model.Reservation;
import com.example.reservationservice.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "notification-service",
        configuration = FeignConfig.class
)
public interface NotificationClient {

    @PostMapping("/notify/reservation")
    void sendReservationCreated(@RequestBody NotificationRequest request);
}