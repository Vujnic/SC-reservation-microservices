package com.example.reservationservice.dto;

import lombok.*;


@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservationDTO {
    private Long id;
    private Long clientId;
    private Long timeSlotId;
    private String status;
}
