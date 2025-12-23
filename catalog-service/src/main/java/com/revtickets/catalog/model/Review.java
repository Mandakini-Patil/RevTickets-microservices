package com.revtickets.catalog.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long userId; // MySQL Ref
    private String userName;
    private Long eventId; // MySQL Ref (Event/Movie)
    private Double rating;
    private String comment; // Using default 255 chars, assuming short comments or use @Lob/length for longer
    private int likes;
    private LocalDateTime timestamp;

    public Review(Long userId, String userName, Long eventId, Double rating, String comment) {
        this.userId = userId;
        this.userName = userName;
        this.eventId = eventId;
        this.rating = rating;
        this.comment = comment;
        this.likes = 0;
        this.timestamp = LocalDateTime.now();
    }
}
