package com.travelplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travelplanner.model.Trip;

public interface TripRepository extends JpaRepository<Trip, Long> {

}