package com.revtickets.booking.dto;

import lombok.Data;
import java.util.List;

@Data
public class ShowDto {
    private Long id;
    private Long movieId;
    private Long eventId;
    private String theater;
    private String showTime;
    private String showDate;
    private Double price;
    private Integer availableSeats;
    private List<String> bookedSeats;
}
