package com.hm.uber.uberApp.services.impl;

import com.hm.uber.uberApp.dto.RideRequestDto;
import com.hm.uber.uberApp.entities.Driver;
import com.hm.uber.uberApp.entities.Ride;
import com.hm.uber.uberApp.entities.enums.RideStatus;
import com.hm.uber.uberApp.services.RideServiced;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class RideServicedImpl implements RideServiced {
    @Override
    public Ride getRideById(Long rideId) {
        return null;
    }

    @Override
    public void matchWithDrivers(RideRequestDto rideRequestDto) {

    }

    @Override
    public Ride createNewRide(RideRequestDto rideRequestDto, Driver driver) {
        return null;
    }

    @Override
    public Ride updateRideStatus(Long rideId, RideStatus rideStatus) {
        return null;
    }

    @Override
    public Page<Ride> getAllRidesOfRider(Long riderId, PageRequest pageRequest) {
        return null;
    }

    @Override
    public Page<Ride> getAllRidesOfDriver(Long driverId, PageRequest pageRequest) {
        return null;
    }
}
