package com.example.reservationservice.service;

import com.example.reservationservice.model.TimeSlot;

import java.util.List;

public interface TimeSlotService {

    TimeSlot create(TimeSlot ts);

    TimeSlot get(Long id);

    List<TimeSlot> getForTable(Long tableId);

    void delete(Long id);
}
