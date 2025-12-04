package com.example.reservationservice.dto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class CreateReservationRequest {
    private Long clientId;
    private Long timeSlotId;
}
