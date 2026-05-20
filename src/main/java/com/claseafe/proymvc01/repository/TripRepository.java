package com.claseafe.proymvc01.repository;

import com.claseafe.proymvc01.model.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TripRepository extends JpaRepository<Trip, Integer> {
}
