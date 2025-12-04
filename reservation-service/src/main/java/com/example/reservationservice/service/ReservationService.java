package com.example.reservationservice.service;

import com.example.reservationservice.dto.CreateReservationRequest;
import com.example.reservationservice.dto.ReservationDTO;
import com.example.reservationservice.dto.UpdateReservationRequest;

import java.util.List;

public interface ReservationService {

    ReservationDTO create(CreateReservationRequest request);

    ReservationDTO cancel(Long id);

    ReservationDTO update(Long id, UpdateReservationRequest request);

    ReservationDTO getById(Long id);

    List<ReservationDTO> getReservationsByClient(Long clientId);

}