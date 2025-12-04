package com.example.notificationservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReservationDTO {
    private Long id;
    private Long clientId;
    private Long timeSlotId;
    private String status;
}