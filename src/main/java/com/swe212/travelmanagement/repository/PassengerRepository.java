package com.swe212.travelmanagement.repository;

import com.swe212.travelmanagement.entity.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassengerRepository extends JpaRepository<Passenger, Integer> {
}
