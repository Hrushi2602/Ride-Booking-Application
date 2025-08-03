package com.hm.uber.uberApp.strategies;

import com.hm.uber.uberApp.dto.RideRequestDto;
import com.hm.uber.uberApp.entities.RideRequest;

public interface RideFareCalculationStrategy {

    double calculateFare(RideRequest rideRequest);
}
