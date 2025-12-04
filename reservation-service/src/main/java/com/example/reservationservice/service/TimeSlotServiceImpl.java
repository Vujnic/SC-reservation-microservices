package com.example.reservationservice.service;

import com.example.reservationservice.model.TimeSlot;
import com.example.reservationservice.repository.RestaurantTableRepository;
import com.example.reservationservice.repository.TimeSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TimeSlotServiceImpl implements TimeSlotService {

    @Autowired
    private TimeSlotRepository repo;

    @Autowired
    private RestaurantTableRepository tableRepo;

    @Override
    public TimeSlot create(TimeSlot ts) {

        var table = tableRepo.findById(ts.getTable().getId())
                .orElseThrow(() -> new RuntimeException("Table not found"));

        ts.setTable(table);
        ts.setAvailable(true);

        return repo.save(ts);
    }

    @Override
    public TimeSlot get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("TimeSlot not found"));
    }

    @Override
    public List<TimeSlot> getForTable(Long tableId) {
        return repo.findByTableId(tableId);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
