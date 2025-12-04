package com.example.reservationservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificationRequest {
    private UserInfoDTO user;
    private ReservationDTO reservation;
}