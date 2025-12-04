package com.example.userservice.model;

import jakarta.persistence.Embeddable;
import java.time.LocalDate;


@Embeddable
public class ManagerData {

    private String restaurantName;
    private LocalDate employmentDate;

    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }

    public LocalDate getEmploymentDate() { return employmentDate; }
    public void setEmploymentDate(LocalDate employmentDate) { this.employmentDate = employmentDate; }
}
