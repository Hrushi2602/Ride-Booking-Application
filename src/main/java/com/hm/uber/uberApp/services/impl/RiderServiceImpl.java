package com.hm.uber.uberApp.services.impl;

import com.hm.uber.uberApp.dto.DriverDto;
import com.hm.uber.uberApp.dto.RideDto;
import com.hm.uber.uberApp.dto.RideRequestDto;
import com.hm.uber.uberApp.dto.RiderDto;
import com.hm.uber.uberApp.entities.RideRequest;
import com.hm.uber.uberApp.entities.enums.RideRequestStatus;
import com.hm.uber.uberApp.repositories.RideRequestRepository;
import com.hm.uber.uberApp.services.RiderService;
import com.hm.uber.uberApp.strategies.DriverMatchingStrategy;
import com.hm.uber.uberApp.strategies.RideFareCalculationStrategy;
import com.hm.uber.uberApp.strategies.impl.DriverMatchingNearestDriverStrategy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RiderServiceImpl implements RiderService {

    private  final ModelMapper modelMapper;
//    private final RideFareCalculationStrategy rideFareCalculationStrategy;
 //   private  final DriverMatchingStrategy driverMatchingStrategy;
    private  final RideRequestRepository rideRequestRepository;


    @Override
    public RideRequestDto requestRide(RideRequestDto rideRequestDto) {

        RideRequest rideRequest =modelMapper.map(rideRequestDto, RideRequest.class);
        rideRequest.setRideRequestStatus(RideRequestStatus.PENDING);

//        Double fare = rideFareCalculationStrategy.calculateFare(rideRequest);
//        rideRequest.setFare(fare);

        RideRequest savedRideRequest = rideRequestRepository.save(rideRequest);
      //  driverMatchingStrategy.findMatchingDriver(rideRequest);

        log.info(rideRequest.toString());
        return  modelMapper.map(savedRideRequest, RideRequestDto.class);
    }

    @Override
    public RideDto cancelRide(Long rideId) {
        return null;
    }

    @Override
    public DriverDto rateDriver(Long rideId, Integer rating) {
        return null;
    }

    @Override
    public RiderDto getMyProfile() {
        return null;
    }

    @Override
    public List<RideDto> getAllMyRides() {
        return null;
    }
}
