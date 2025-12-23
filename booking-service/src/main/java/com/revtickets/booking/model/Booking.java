package com.revtickets.booking.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "bookings")
@Data
@NoArgsConstructor
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "user_id")
    private Long userId;
    
    @Column(name = "event_id")
    private Long eventId;

    @Column(name = "show_id")
    private Long showId;

    @Column(name = "travel_id")
    private Long travelId;
    
    @ElementCollection
    private List<String> seats;
    
    private Double totalPrice;
    private String status = "PENDING";
    private LocalDateTime bookingDate = LocalDateTime.now();
    
    @Column(name = "payment_id")
    private String paymentId; // Captured from frontend JSON and stored in DB
    
    @Transient
    private String userEmail; // Capture userEmail from frontend JSON
}
