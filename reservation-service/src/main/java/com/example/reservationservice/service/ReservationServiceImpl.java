package com.example.reservationservice.service;

import com.example.reservationservice.client.NotificationClient;
import com.example.reservationservice.client.UserClient;
import com.example.reservationservice.dto.*;
import com.example.reservationservice.model.*;
import com.example.reservationservice.repository.ReservationRepository;
import com.example.reservationservice.repository.TimeSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationServiceImpl implements ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private UserClient userClient;

    @Autowired
    private TimeSlotRepository timeSlotRepository;


    @Autowired
    private NotificationClient notificationClient;

    @Override
    public ReservationDTO create(CreateReservationRequest request) {

        TimeSlot ts = timeSlotRepository.findById(request.getTimeSlotId())
                .orElseThrow(() -> new RuntimeException("TimeSlot not found"));

        if (!ts.isAvailable()) {
            throw new RuntimeException("TimeSlot already booked");
        }

        if (ts.getStartTime().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Cannot create reservation for past time slot");
        }

        ts.setAvailable(false);
        timeSlotRepository.save(ts);

        Reservation reservation = new Reservation();
        reservation.setClientId(request.getClientId());
        reservation.setTimeSlot(ts);
        reservation.setStatus(ReservationStatus.CREATED);

        Reservation saved = reservationRepository.save(reservation);

        userClient.incrementReservationCount(request.getClientId());

        UserInfoDTO user = userClient.getUserById(saved.getClientId());

        NotificationRequest notification = new NotificationRequest();
        notification.setUser(user);
        notification.setReservation(toDTO(saved));

        notificationClient.sendReservationCreated(notification);

        return toDTO(saved);
    }

    @Override
    public ReservationDTO cancel(Long id) {

        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        r.setStatus(ReservationStatus.CANCELED);
        reservationRepository.save(r);

        // free timeslot
        TimeSlot ts = r.getTimeSlot();
        ts.setAvailable(true);
        timeSlotRepository.save(ts);

        userClient.decrementReservationCount(r.getClientId());

        UserInfoDTO user = userClient.getUserById(r.getClientId());

        NotificationRequest notification = new NotificationRequest();
        notification.setUser(user);
        notification.setReservation(toDTO(r));

        notificationClient.sendReservationCreated(notification);

        return toDTO(r);
    }

    @Override
    public ReservationDTO update(Long id, UpdateReservationRequest request) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        r.setStatus(request.getStatus());
        reservationRepository.save(r);

        return toDTO(r);
    }

    @Override
    public ReservationDTO getById(Long id) {
        return reservationRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
    }

    @Override
    public List<ReservationDTO> getReservationsByClient(Long clientId) {
        return reservationRepository.findByClientId(clientId)
                .stream()
                .map(this::toDTO)
                .toList();
    }



    private ReservationDTO toDTO(Reservation r) {
        return new ReservationDTO(
                r.getId(),
                r.getClientId(),
                r.getTimeSlot().getId(),
                r.getStatus().name()
        );
    }
}