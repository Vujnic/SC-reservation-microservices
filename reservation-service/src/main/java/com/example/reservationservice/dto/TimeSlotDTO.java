package com.example.reservationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TimeSlotDTO {

    private Long id;
    private Long tableId;
    private int tableNumber;
    private int capacity;
    private String zone;

    private String restaurantName;
    private String restaurantAddress;
    private String cuisineType;

    private String startTime;
    private String endTime;
}