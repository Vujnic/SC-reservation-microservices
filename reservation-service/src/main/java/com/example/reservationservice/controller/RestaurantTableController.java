package com.example.reservationservice.controller;

import com.example.reservationservice.model.RestaurantTable;
import com.example.reservationservice.repository.RestaurantTableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tables")
public class RestaurantTableController {

    @Autowired
    private RestaurantTableRepository repo;

    @PostMapping
    public RestaurantTable create(@RequestBody RestaurantTable table) {
        return repo.save(table);
    }

    @GetMapping
    public List<RestaurantTable> all() {
        return repo.findAll();
    }
}