package com.example.reservationservice.dto;

import com.example.reservationservice.model.ReservationStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateReservationRequest {
    private ReservationStatus status;
}