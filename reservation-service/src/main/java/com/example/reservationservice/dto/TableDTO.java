package com.example.reservationservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TableDTO {

    private Long id;
    private int tableNumber;
    private int capacity;
    private String zone;
}