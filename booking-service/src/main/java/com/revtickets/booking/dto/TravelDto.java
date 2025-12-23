package com.revtickets.booking.dto;

import lombok.Data;

@Data
public class TravelDto {
    private Long id;
    private String type;
    private String operator;
    private String vehicleNumber;
    private String departure;
    private String arrival;
    private String departureTime;
    private Double price;
}
