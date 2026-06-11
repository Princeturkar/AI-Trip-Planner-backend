package com.travelplanner.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.travelplanner.model.Trip;
import com.travelplanner.model.User;
import com.travelplanner.repository.TripRepository;
import com.travelplanner.repository.UserRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TripRepository tripRepository;

    @GetMapping("/users")
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    @GetMapping("/trips")
    public List<Trip> getAllTrips() {

        return tripRepository.findAll();
    }

    @DeleteMapping("/user/{id}")
    public String deleteUser(@PathVariable Long id) {

        userRepository.deleteById(id);

        return "User Deleted";
    }

    @DeleteMapping("/trip/{id}")
    public String deleteTrip(@PathVariable Long id) {

        tripRepository.deleteById(id);

        return "Trip Deleted";
    }
}