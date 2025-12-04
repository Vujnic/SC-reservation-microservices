package com.example.userservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class EditProfileRequest {

    private String username;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
}
