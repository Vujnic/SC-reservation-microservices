package com.example.reservationservice.repository;

import com.example.reservationservice.model.TimeSlot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TimeSlotRepository extends JpaRepository<TimeSlot, Long> {

    List<TimeSlot> findByAvailableIsTrueAndStartTimeBetween(
            LocalDateTime from,
            LocalDateTime to
    );

    List<TimeSlot> findByTableId(Long tableId);

    boolean existsByTableIdAndStartTimeLessThanAndEndTimeGreaterThan(
            Long tableId,
            LocalDateTime end,
            LocalDateTime start
    );
}