package com.hm.uber.uberApp.services;

import com.hm.uber.uberApp.dto.DriverDto;
import com.hm.uber.uberApp.dto.RideDto;
import com.hm.uber.uberApp.dto.RideRequestDto;
import com.hm.uber.uberApp.dto.RiderDto;

import java.util.List;

public interface RiderService {

    RideRequestDto requestRide(RideRequestDto rideRequestDto);
    RideDto cancelRide(Long rideId);

    DriverDto rateDriver(Long rideId, Integer rating);

    RiderDto getMyProfile();

    List<RideDto> getAllMyRides();

}
