package com.revtickets.booking.dto;

import lombok.Data;
import java.util.List;

@Data
public class EventDto {
    private Long id;
    private String title;
    private String category;
    private String date;
    private String location;
    // add other necessary fields
}
