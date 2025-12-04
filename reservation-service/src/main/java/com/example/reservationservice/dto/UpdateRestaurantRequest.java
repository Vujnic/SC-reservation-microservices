package com.example.reservationservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRestaurantRequest {

    private String name;
    private String address;
    private String description;
    private Integer tableCount;
    private String workingHours;
    private String cuisineType;
}