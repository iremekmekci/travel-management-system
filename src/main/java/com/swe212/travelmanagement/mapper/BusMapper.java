package com.swe212.travelmanagement.mapper;

import com.swe212.travelmanagement.dto.BusDto;
import com.swe212.travelmanagement.entity.Bus;
import org.springframework.stereotype.Component;

@Component
public class BusMapper {

    public BusDto toDto(Bus b) {
        BusDto dto = new BusDto();
        dto.setId(b.getId());
        dto.setAgency(b.getAgency());
        dto.setOrigin(b.getOrigin());
        dto.setDestination(b.getDestination());
        return dto;
    }

    public Bus toEntity(BusDto dto) {
        Bus b = new Bus();
        b.setId(dto.getId());
        b.setAgency(dto.getAgency());
        b.setOrigin(dto.getOrigin());
        b.setDestination(dto.getDestination());
        return b;
    }
}
