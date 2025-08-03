package com.hm.uber.uberApp.dto;

import com.hm.uber.uberApp.entities.Driver;
import com.hm.uber.uberApp.entities.Rider;
import com.hm.uber.uberApp.entities.enums.PaymentMethod;
import com.hm.uber.uberApp.entities.enums.RideStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.locationtech.jts.geom.Point;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RideDto {

    private Long id;
    private Point pickupLocation;

    private Point dropOffLocation;

    private LocalDateTime createdTime;

    private RiderDto rider;

    private DriverDto driver;


    private PaymentMethod paymentMethod;

    private RideStatus rideStatus;

    private Double fare;
    private LocalDateTime startedAt;
    private  LocalDateTime endedAt;
}
