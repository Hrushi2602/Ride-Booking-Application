package com.hm.uber.uberApp.strategies.impl;

import com.hm.uber.uberApp.dto.RideRequestDto;
import com.hm.uber.uberApp.entities.RideRequest;
import com.hm.uber.uberApp.strategies.RideFareCalculationStrategy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier
public class RideFareSurgePricingFareCalculationStrategy implements RideFareCalculationStrategy {
    @Override
    public double calculateFare(RideRequest rideRequest) {
        return 0;
    }
}
