package com.example.reservationservice.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clientId;

    @ManyToOne(optional = false)
    private TimeSlot timeSlot;

    @Enumerated(EnumType.STRING)
    private ReservationStatus status;
}