package com.hm.uber.uberApp.strategies;

import com.hm.uber.uberApp.dto.RideRequestDto;
import com.hm.uber.uberApp.entities.Driver;
import com.hm.uber.uberApp.entities.RideRequest;

import java.util.List;

public interface DriverMatchingStrategy {

    public List<Driver> findMatchingDriver(RideRequest rideRequest);
}
