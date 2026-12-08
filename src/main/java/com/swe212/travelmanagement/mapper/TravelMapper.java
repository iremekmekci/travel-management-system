package com.swe212.travelmanagement.mapper;

import com.swe212.travelmanagement.dto.TravelDto;
import com.swe212.travelmanagement.entity.Travel;
import org.springframework.stereotype.Component;

@Component
public class TravelMapper {

    public TravelDto toDto(Travel t) {
        TravelDto dto = new TravelDto();
        dto.setId(t.getId());
        dto.setPassengerId(t.getPassenger().getId());
        dto.setPassengerName(t.getPassenger().getName());
        dto.setBusId(t.getBus().getId());
        dto.setBusAgency(t.getBus().getAgency());
        dto.setBusOrigin(t.getBus().getOrigin());
        dto.setBusDestination(t.getBus().getDestination());
        dto.setDate(t.getDate());
        dto.setTime(t.getTime());
        dto.setPrice(t.getPrice());
        dto.setSeat(t.getSeat());
        return dto;
    }
}
