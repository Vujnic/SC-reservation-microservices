package com.example.reservationservice.service;

import com.example.reservationservice.dto.*;
import com.example.reservationservice.model.Restaurant;
import com.example.reservationservice.model.RestaurantTable;
import com.example.reservationservice.model.TimeSlot;
import com.example.reservationservice.repository.RestaurantRepository;
import com.example.reservationservice.repository.RestaurantTableRepository;
import com.example.reservationservice.repository.TimeSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private RestaurantTableRepository tableRepository;

    @Autowired
    private TimeSlotRepository timeSlotRepository;

    // ---------------- RESTORANI ----------------

    @Override
    public RestaurantDTO createRestaurant(CreateRestaurantRequest req) {
        Restaurant r = new Restaurant();
        r.setManagerId(req.getManagerId());
        r.setName(req.getName());
        r.setAddress(req.getAddress());
        r.setDescription(req.getDescription());
        r.setTableCount(req.getTableCount());
        r.setWorkingHours(req.getWorkingHours());
        r.setCuisineType(req.getCuisineType());

        return toRestaurantDTO(restaurantRepository.save(r));
    }

    @Override
    public RestaurantDTO updateRestaurant(Long id, UpdateRestaurantRequest req) {
        Restaurant r = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        if (req.getName() != null) r.setName(req.getName());
        if (req.getAddress() != null) r.setAddress(req.getAddress());
        if (req.getDescription() != null) r.setDescription(req.getDescription());
        if (req.getTableCount() != null) r.setTableCount(req.getTableCount());
        if (req.getWorkingHours() != null) r.setWorkingHours(req.getWorkingHours());
        if (req.getCuisineType() != null) r.setCuisineType(req.getCuisineType());

        return toRestaurantDTO(restaurantRepository.save(r));
    }

    @Override
    public RestaurantDTO getRestaurant(Long id) {
        return restaurantRepository.findById(id)
                .map(this::toRestaurantDTO)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    @Override
    public List<RestaurantDTO> getAllRestaurants() {
        return restaurantRepository.findAll()
                .stream()
                .map(this::toRestaurantDTO)
                .collect(Collectors.toList());
    }

    private RestaurantDTO toRestaurantDTO(Restaurant r) {
        return new RestaurantDTO(
                r.getId(),
                r.getManagerId(),
                r.getName(),
                r.getAddress(),
                r.getDescription(),
                r.getTableCount(),
                r.getWorkingHours(),
                r.getCuisineType()
        );
    }

    // ---------------- STOLOVI ----------------

    @Override
    public TableDTO createTable(Long restaurantId, CreateTableRequest req) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        RestaurantTable t = new RestaurantTable();
        t.setRestaurant(restaurant);
        t.setTableNumber(req.getTableNumber());
        t.setCapacity(req.getCapacity());
        t.setZone(req.getZone());

        RestaurantTable saved = tableRepository.save(t);

        restaurant.setTableCount(restaurant.getTableCount() + 1);
        restaurantRepository.save(restaurant);

        return new TableDTO(
                saved.getId(),
                saved.getTableNumber(),
                saved.getCapacity(),
                saved.getZone()
        );
    }

    @Override
    public List<TableDTO> getTablesForRestaurant(Long restaurantId) {
        Restaurant r = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));

        return tableRepository.findByRestaurant(r)
                .stream()
                .map(t -> new TableDTO(t.getId(), t.getTableNumber(), t.getCapacity(), t.getZone()))
                .collect(Collectors.toList());
    }

    // ---------------- TIMESLOTOVI ----------------

    @Override
    public TimeSlotDTO createTimeSlot(Long restaurantId, Long tableId, CreateTimeSlotRequest req) {

        RestaurantTable table = tableRepository.findById(tableId)
                .orElseThrow(() -> new RuntimeException("Table not found"));

        if (!table.getRestaurant().getId().equals(restaurantId)) {
            throw new RuntimeException("Table does not belong to the restaurant");
        }

        LocalDateTime start = LocalDateTime.parse(req.getStartTime());
        LocalDateTime end = LocalDateTime.parse(req.getEndTime());

        if (!start.isBefore(end)) {
            throw new RuntimeException("Start time must be before end time");
        }

        if (start.isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Cannot create time slot in the past");
        }

        boolean overlap = timeSlotRepository
                .existsByTableIdAndStartTimeLessThanAndEndTimeGreaterThan(
                        tableId,
                        end,
                        start
                );

        if (overlap) {
            throw new RuntimeException("TimeSlot overlaps with an existing slot");
        }


        TimeSlot ts = new TimeSlot();
        ts.setTable(table);
        ts.setStartTime(LocalDateTime.parse(req.getStartTime()));
        ts.setEndTime(LocalDateTime.parse(req.getEndTime()));
        ts.setAvailable(true);

        return toTimeSlotDTO(timeSlotRepository.save(ts));
    }

    @Override
    public List<TimeSlotDTO> getAvailableSlots(String dateStr, Integer people, String cuisineType, String location) {

        LocalDate date = LocalDate.parse(dateStr);
        LocalDateTime from = date.atStartOfDay();
        LocalDateTime to = date.atTime(LocalTime.MAX);

        List<TimeSlot> slots = timeSlotRepository
                .findByAvailableIsTrueAndStartTimeBetween(from, to);

        return slots.stream()
                .filter(ts -> {
                    Restaurant r = ts.getTable().getRestaurant();

                    if (people != null && ts.getTable().getCapacity() < people) return false;
                    if (cuisineType != null && !cuisineType.isBlank()
                            && !r.getCuisineType().equalsIgnoreCase(cuisineType)) return false;
                    if (location != null && !location.isBlank()
                            && !r.getAddress().toLowerCase().contains(location.toLowerCase())) return false;

                    return true;
                })
                .map(this::toTimeSlotDTO)
                .collect(Collectors.toList());
    }

    private TimeSlotDTO toTimeSlotDTO(TimeSlot ts) {
        RestaurantTable t = ts.getTable();
        Restaurant r = t.getRestaurant();

        return new TimeSlotDTO(
                ts.getId(),
                t.getId(),
                t.getTableNumber(),
                t.getCapacity(),
                t.getZone(),
                r.getName(),
                r.getAddress(),
                r.getCuisineType(),
                ts.getStartTime().toString(),
                ts.getEndTime().toString()
        );
    }
}