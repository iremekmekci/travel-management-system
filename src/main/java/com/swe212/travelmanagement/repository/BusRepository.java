package com.swe212.travelmanagement.repository;

import com.swe212.travelmanagement.entity.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRepository extends JpaRepository<Bus, Integer> {
}
