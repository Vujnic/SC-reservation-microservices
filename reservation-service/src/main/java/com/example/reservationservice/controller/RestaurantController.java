package com.example.reservationservice.controller;

import com.example.reservationservice.dto.*;
import com.example.reservationservice.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    // ------- RESTORAN -------

    @PostMapping
    public RestaurantDTO createRestaurant(@RequestBody CreateRestaurantRequest req) {
        return restaurantService.createRestaurant(req);
    }

    @PutMapping("/{id}")
    public RestaurantDTO updateRestaurant(@PathVariable Long id,
                                          @RequestBody UpdateRestaurantRequest req) {
        return restaurantService.updateRestaurant(id, req);
    }

    @GetMapping
    public List<RestaurantDTO> getAll() {
        return restaurantService.getAllRestaurants();
    }

    @GetMapping("/{id}")
    public RestaurantDTO getOne(@PathVariable Long id) {
        return restaurantService.getRestaurant(id);
    }

    // ------- STOLOVI -------

    @PostMapping("/{restaurantId}/tables")
    public TableDTO createTable(@PathVariable Long restaurantId,
                                @RequestBody CreateTableRequest req) {
        return restaurantService.createTable(restaurantId, req);
    }

    @GetMapping("/{restaurantId}/tables")
    public List<TableDTO> getTables(@PathVariable Long restaurantId) {
        return restaurantService.getTablesForRestaurant(restaurantId);
    }

    // ------- TIMESLOTOVI -------

    @PostMapping("/{restaurantId}/tables/{tableId}/timeslots")
    public TimeSlotDTO createTimeSlot(@PathVariable Long restaurantId,
                                      @PathVariable Long tableId,
                                      @RequestBody CreateTimeSlotRequest req) {
        return restaurantService.createTimeSlot(restaurantId, tableId, req);
    }

    @GetMapping("/available")
    public List<TimeSlotDTO> getAvailable(
            @RequestParam String date,
            @RequestParam(required = false) Integer people,
            @RequestParam(required = false) String cuisineType,
            @RequestParam(required = false) String location
    ) {
        return restaurantService.getAvailableSlots(date, people, cuisineType, location);
    }
}