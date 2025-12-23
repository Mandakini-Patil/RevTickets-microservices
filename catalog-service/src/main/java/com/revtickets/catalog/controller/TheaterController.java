package com.revtickets.catalog.controller;

import com.revtickets.catalog.model.Theater;
import com.revtickets.catalog.repository.TheaterRepository;
import com.revtickets.catalog.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/theaters")
public class TheaterController {

    @Autowired
    private TheaterRepository theaterRepository;
    
    @Autowired
    private EventService eventService;

    @GetMapping
    public ResponseEntity<List<Theater>> getAllTheaters() {
        List<Theater> theaters = theaterRepository.findByIsActiveTrue();
        return ResponseEntity.ok(theaters);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Theater> getTheater(@PathVariable Long id) {
        Theater theater = theaterRepository.findById(id).orElse(null);
        return theater != null ? ResponseEntity.ok(theater) : ResponseEntity.notFound().build();
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<Theater>> getTheatersByCity(@PathVariable String city) {
        List<Theater> theaters = theaterRepository.findByCity(city);
        return ResponseEntity.ok(theaters);
    }

    @PostMapping
    public ResponseEntity<Theater> createTheater(@RequestBody Theater theater) {
        if (theater.getIsActive() == null) {
            theater.setIsActive(true);
        }
        Theater savedTheater = theaterRepository.save(theater);
        return ResponseEntity.ok(savedTheater);
    }

    @PostMapping("/seed")
    public ResponseEntity<?> seedTheaters() {
        try {
            eventService.seedTheaters();
            long count = theaterRepository.count();
            return ResponseEntity.ok(Map.of("message", "Theaters seeded successfully", "count", count));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }
}
