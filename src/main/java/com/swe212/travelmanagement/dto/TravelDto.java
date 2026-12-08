package com.swe212.travelmanagement.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class TravelDto {
    private Long id;
    private Integer passengerId;
    private String passengerName;
    private Integer busId;
    private String busAgency;
    private String busOrigin;
    private String busDestination;
    private LocalDate date;
    private LocalTime time;
    private BigDecimal price;
    private Integer seat;
}
