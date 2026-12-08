package com.swe212.travelmanagement.service;

import com.swe212.travelmanagement.dto.TravelDto;
import com.swe212.travelmanagement.entity.Bus;
import com.swe212.travelmanagement.entity.Passenger;
import com.swe212.travelmanagement.entity.Travel;
import com.swe212.travelmanagement.mapper.TravelMapper;
import com.swe212.travelmanagement.repository.BusRepository;
import com.swe212.travelmanagement.repository.PassengerRepository;
import com.swe212.travelmanagement.repository.TravelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TravelService {

    private final TravelRepository travelRepository;
    private final PassengerRepository passengerRepository;
    private final BusRepository busRepository;
    private final TravelMapper travelMapper;

    public List<TravelDto> findAll() {
        return travelRepository.findAll().stream()
                .map(travelMapper::toDto)
                .collect(Collectors.toList());
    }

    public TravelDto findById(Long id) {
        return travelRepository.findById(id)
                .map(travelMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Travel not found: " + id));
    }

    public void save(TravelDto dto) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        boolean isNew = (dto.getId() == null);

        Passenger passenger = passengerRepository.findById(dto.getPassengerId())
                .orElseThrow(() -> new RuntimeException("Passenger not found: " + dto.getPassengerId()));
        Bus bus = busRepository.findById(dto.getBusId())
                .orElseThrow(() -> new RuntimeException("Bus not found: " + dto.getBusId()));

        Travel travel = new Travel();
        travel.setId(dto.getId());
        travel.setPassenger(passenger);
        travel.setBus(bus);
        travel.setDate(dto.getDate());
        travel.setTime(dto.getTime());
        travel.setPrice(dto.getPrice());
        travel.setSeat(dto.getSeat());

        travelRepository.save(travel);

        if (isNew) {
            log.info("New travel created by user: {}", username);
        }
    }

    public void delete(Long id) {
        travelRepository.deleteById(id);
    }
}
