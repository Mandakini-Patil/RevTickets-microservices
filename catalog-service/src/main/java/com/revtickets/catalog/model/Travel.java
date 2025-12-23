package com.revtickets.catalog.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "travels")
@Data
@NoArgsConstructor
public class Travel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String type; // "flight", "bus", "train"
    private String operator;
    @Column(name = "vehicle_number")
    private String vehicleNumber;
    
    private String departure;
    private String arrival;
    
    @Column(name = "departure_time")
    private String departureTime;
    
    @Column(name = "arrival_time")
    private String arrivalTime;
    
    private String duration;
    private Double price;
    
    @Column(name = "available_seats")
    private Integer availableSeats;
    
    private Double rating;
    
    @ElementCollection
    private String[] amenities;
}
