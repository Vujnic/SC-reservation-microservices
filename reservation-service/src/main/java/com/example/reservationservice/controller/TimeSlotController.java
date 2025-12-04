package com.example.reservationservice.controller;

import com.example.reservationservice.model.TimeSlot;
import com.example.reservationservice.repository.TimeSlotRepository;
import com.example.reservationservice.service.TimeSlotService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/timeslots")
public class TimeSlotController {

    @Autowired
    private TimeSlotService service;

    @PostMapping
    public TimeSlot create(@RequestBody TimeSlot ts) {
        return service.create(ts);
    }

    @GetMapping("/{id}")
    public TimeSlot get(@PathVariable Long id) {
        return service.get(id);
    }

    @GetMapping("/table/{tableId}")
    public List<TimeSlot> list(@PathVariable Long tableId) {
        return service.getForTable(tableId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}