package com.hm.uber.uberApp.controllers;

import com.hm.uber.uberApp.dto.RideRequestDto;
import com.hm.uber.uberApp.services.RiderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rider")
@RequiredArgsConstructor
public class RiderController {

    private final RiderService riderService;

    @PostMapping("/requestRide")
    public ResponseEntity<RideRequestDto> rideRequestDto(@RequestBody RideRequestDto rideRequestDto){

    return ResponseEntity.ok(riderService.requestRide(rideRequestDto));

    }
}
