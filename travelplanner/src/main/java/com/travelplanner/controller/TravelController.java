package com.travelplanner.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.travelplanner.dto.TravelRequest;
import com.travelplanner.model.Trip;
import com.travelplanner.service.AIService;
import com.travelplanner.service.TripService;

@RestController
@RequestMapping("/api/travel")
@CrossOrigin("*")
public class TravelController {

    @Autowired
    private TripService tripService;

    @Autowired
    private AIService aiService;

    @PostMapping("/generate")
    public String generateTrip(@RequestBody TravelRequest request) {

        return aiService.generateItinerary(
                request.getDestination(),
                request.getBudget()
        );
    }

    @PostMapping("/save")
    public Trip saveTrip(@RequestBody Trip trip) {
        return tripService.saveTrip(trip);
    }

    @GetMapping("/all")
    public List<Trip> getAllTrips() {
        return tripService.getAllTrips();
    }
}