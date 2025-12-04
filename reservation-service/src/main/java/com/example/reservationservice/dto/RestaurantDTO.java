package com.example.reservationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RestaurantDTO {

    private Long id;
    private Long managerId;
    private String name;
    private String address;
    private String description;
    private int tableCount;
    private String workingHours;
    private String cuisineType;
}