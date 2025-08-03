package com.hm.uber.uberApp.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RiderDto {
    private UserDto user;
    private Double rating;
}
