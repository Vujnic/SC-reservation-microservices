package com.example.reservationservice.repository;

import com.example.reservationservice.model.Restaurant;
import com.example.reservationservice.model.RestaurantTable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RestaurantTableRepository extends JpaRepository<RestaurantTable, Long> {

    List<RestaurantTable> findByRestaurant(Restaurant restaurant);
}