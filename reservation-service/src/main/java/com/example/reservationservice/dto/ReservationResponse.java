package com.example.reservationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ReservationResponse {
    private Long id;
    private Long clientId;
    private Long managerId;
    private String serviceType;
    private String date;
    private String status;
}