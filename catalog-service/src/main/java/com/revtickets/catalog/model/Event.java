package com.revtickets.catalog.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;
    
    @Column(length = 1000)
    private String description;
    
    private String category;
    
    @Column(name = "image_url")
    private String imageUrl;
    
    private Double rating;
    
    @ElementCollection
    private List<String> genres;
    
    private Double price;
    private String genre;
    private Integer duration;
    
    @Column(name = "release_date")
    private String releaseDate;
    
    private String language;
    private String format;
    private String location;
    
    @Column(name = "event_date")
    private String eventDate;
    
    private Integer seats;
    private Integer speakers;
    
    @Column(name = "is_new_release")
    private Boolean isNewRelease;
    
    private String industry;
}
