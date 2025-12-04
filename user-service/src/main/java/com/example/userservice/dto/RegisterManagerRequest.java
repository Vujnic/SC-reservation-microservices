package com.example.userservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class RegisterManagerRequest {

    private String email;
    private String password;
    private String username;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;

    private String restaurantName;
    private LocalDate employmentDate;
}
