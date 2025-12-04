package com.example.reservationservice.service;

import com.example.reservationservice.dto.*;

import java.util.List;

public interface RestaurantService {

    // RESTORAN
    RestaurantDTO createRestaurant(CreateRestaurantRequest req);
    RestaurantDTO updateRestaurant(Long id, UpdateRestaurantRequest req);
    RestaurantDTO getRestaurant(Long id);
    List<RestaurantDTO> getAllRestaurants();

    // STOLOVI
    TableDTO createTable(Long restaurantId, CreateTableRequest req);
    List<TableDTO> getTablesForRestaurant(Long restaurantId);

    // TERMINI
    TimeSlotDTO createTimeSlot(Long restaurantId, Long tableId, CreateTimeSlotRequest req);
    List<TimeSlotDTO> getAvailableSlots(String date, Integer people, String cuisineType, String location);
}