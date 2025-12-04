package com.example.reservationservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTableRequest {

    private int tableNumber;
    private int capacity;
    private String zone;
}