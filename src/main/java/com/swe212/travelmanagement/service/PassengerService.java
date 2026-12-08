package com.swe212.travelmanagement.service;

import com.swe212.travelmanagement.dto.PassengerDto;
import com.swe212.travelmanagement.entity.Passenger;
import com.swe212.travelmanagement.mapper.PassengerMapper;
import com.swe212.travelmanagement.repository.PassengerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class PassengerService {

    private final PassengerRepository passengerRepository;
    private final PassengerMapper passengerMapper;

    @Value("${app.upload.dir}")
    private String uploadDir;

    public List<PassengerDto> findAll() {
        return passengerRepository.findAll().stream()
                .map(passengerMapper::toDto)
                .collect(Collectors.toList());
    }

    public PassengerDto findById(Integer id) {
        return passengerRepository.findById(id)
                .map(passengerMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Passenger not found: " + id));
    }

    public void save(PassengerDto dto) throws IOException {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        boolean isNew = (dto.getId() == null);

        Passenger passenger = passengerMapper.toEntity(dto);

        MultipartFile file = dto.getImageFile();
        if (file != null && !file.isEmpty()) {
            String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            Files.copy(file.getInputStream(), uploadPath.resolve(filename), StandardCopyOption.REPLACE_EXISTING);
            passenger.setImagePath(filename);
        }

        passengerRepository.save(passenger);

        if (isNew) {
            log.info("New passenger created by user: {}", username);
        }
    }

    public void delete(Integer id) {
        passengerRepository.deleteById(id);
    }
}
