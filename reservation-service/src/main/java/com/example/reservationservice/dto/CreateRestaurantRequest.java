package com.example.reservationservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateRestaurantRequest {

    private Long managerId;
    private String name;
    private String address;
    private String description;
    private int tableCount;
    private String workingHours;
    private String cuisineType;
}