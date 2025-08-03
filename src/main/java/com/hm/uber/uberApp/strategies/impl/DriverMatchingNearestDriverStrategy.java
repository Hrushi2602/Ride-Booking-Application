package com.hm.uber.uberApp.strategies.impl;

import com.hm.uber.uberApp.dto.RideRequestDto;
import com.hm.uber.uberApp.entities.Driver;
import com.hm.uber.uberApp.entities.RideRequest;
import com.hm.uber.uberApp.strategies.DriverMatchingStrategy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverMatchingNearestDriverStrategy implements DriverMatchingStrategy {
    @Override
    public List<Driver> findMatchingDriver(RideRequest rideRequest) {
        return List.of();
    }
}
