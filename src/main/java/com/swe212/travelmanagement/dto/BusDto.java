package com.swe212.travelmanagement.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BusDto {
    private Integer id;
    private String agency;
    private String origin;
    private String destination;
}
