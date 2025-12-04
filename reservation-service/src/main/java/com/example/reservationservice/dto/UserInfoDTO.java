package com.example.reservationservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserInfoDTO {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private Integer reservationCount;
}