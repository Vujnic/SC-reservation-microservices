package com.example.reservationservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTimeSlotRequest {

    private String startTime;
    private String endTime;
}