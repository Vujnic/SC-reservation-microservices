package com.example.reservationservice.controller;

import com.example.reservationservice.dto.CreateReservationRequest;
import com.example.reservationservice.dto.ReservationDTO;
import com.example.reservationservice.dto.UpdateReservationRequest;
import com.example.reservationservice.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService service;

    @PostMapping
    public ReservationDTO create(@RequestBody CreateReservationRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}/cancel")
    public ReservationDTO cancel(@PathVariable Long id) {
        return service.cancel(id);
    }

    @PutMapping("/{id}")
    public ReservationDTO update(@PathVariable Long id,
                                      @RequestBody UpdateReservationRequest req) {
        return service.update(id, req);
    }

    @GetMapping("/{id}")
    public ReservationDTO get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/by-client/{clientId}")
    public List<ReservationDTO> getByClient(@PathVariable Long clientId) {
        return service.getReservationsByClient(clientId);
    }

}