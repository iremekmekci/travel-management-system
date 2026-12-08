package com.swe212.travelmanagement.mapper;

import com.swe212.travelmanagement.dto.PassengerDto;
import com.swe212.travelmanagement.entity.Passenger;
import org.springframework.stereotype.Component;

@Component
public class PassengerMapper {

    public PassengerDto toDto(Passenger p) {
        PassengerDto dto = new PassengerDto();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setAddress(p.getAddress());
        dto.setTelephone(p.getTelephone());
        dto.setImagePath(p.getImagePath());
        return dto;
    }

    public Passenger toEntity(PassengerDto dto) {
        Passenger p = new Passenger();
        p.setId(dto.getId());
        p.setName(dto.getName());
        p.setAddress(dto.getAddress());
        p.setTelephone(dto.getTelephone());
        p.setImagePath(dto.getImagePath());
        return p;
    }
}
