package com.swe212.travelmanagement.repository;

import com.swe212.travelmanagement.entity.Travel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelRepository extends JpaRepository<Travel, Long> {
}
