package com.hm.uber.uberApp.strategies.impl;

import com.hm.uber.uberApp.dto.RideRequestDto;
import com.hm.uber.uberApp.entities.RideRequest;
import com.hm.uber.uberApp.services.DistanceService;
import com.hm.uber.uberApp.strategies.RideFareCalculationStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RiderFareDefaultFareCalculationStrategy implements RideFareCalculationStrategy {

    private  final DistanceService distanceService;

    @Override
    public double calculateFare(RideRequest rideRequest) {

     return 2.3;

    }
}
