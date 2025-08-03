package com.hm.uber.uberApp.dto;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PointDto {

    private double[] coordinates;

    private String type = "point";

    public PointDto(double[] coordinates) {
    }
}
