package com.swe212.travelmanagement.service;

import com.swe212.travelmanagement.dto.BusDto;
import com.swe212.travelmanagement.entity.Bus;
import com.swe212.travelmanagement.mapper.BusMapper;
import com.swe212.travelmanagement.repository.BusRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BusService {

    private final BusRepository busRepository;
    private final BusMapper busMapper;

    public List<BusDto> findAll() {
        return busRepository.findAll().stream()
                .map(busMapper::toDto)
                .collect(Collectors.toList());
    }

    public BusDto findById(Integer id) {
        return busRepository.findById(id)
                .map(busMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Bus not found: " + id));
    }

    public void save(BusDto dto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        boolean isNew = (dto.getId() == null);
        Bus bus = busMapper.toEntity(dto);
        busRepository.save(bus);
        if (isNew) {
            log.info("New bus created by user: {}", username);
        }
    }

    public void delete(Integer id) {
        busRepository.deleteById(id);
    }
}
