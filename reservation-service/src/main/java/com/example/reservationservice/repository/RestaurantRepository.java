package com.example.reservationservice.repository;

import com.example.reservationservice.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    List<Restaurant> findByManagerId(Long managerId);

}