package com.travelplanner.service;

import org.springframework.stereotype.Service;

@Service
public class AIService {

    public String generateItinerary(String destination, double budget) {

        return """
                Day 1:
                - Visit famous places in """ + destination + """
                - Local food tour

                Day 2:
                - Beach/Mountain activities
                - Shopping

                Day 3:
                - Explore culture and nightlife

                Estimated Budget: ₹""" + budget;
    }
}