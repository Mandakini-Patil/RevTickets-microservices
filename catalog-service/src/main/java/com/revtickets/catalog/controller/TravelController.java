package com.revtickets.catalog.controller;

import com.revtickets.catalog.model.Travel;
import com.revtickets.catalog.service.TravelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/travel")
public class TravelController {

    @Autowired
    private TravelService travelService;

    @GetMapping
    public ResponseEntity<List<Travel>> getAllTravels() {
        List<Travel> travels = travelService.getAllTravels();
        return ResponseEntity.ok(travels);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Travel> getTravelById(@PathVariable Long id) {
        Travel travel = travelService.getTravelById(id);
        if (travel != null) {
            return ResponseEntity.ok(travel);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Travel>> searchTravel(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to) {
        List<Travel> results = travelService.searchTravel(type, from, to);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/flights")
    public ResponseEntity<List<Travel>> getFlights(
            @RequestParam String from,
            @RequestParam String to) {
        List<Travel> flights = travelService.getFlights(from, to);
        return ResponseEntity.ok(flights);
    }

    @GetMapping("/buses")
    public ResponseEntity<List<Travel>> getBuses(
            @RequestParam String from,
            @RequestParam String to) {
        List<Travel> buses = travelService.getBuses(from, to);
        return ResponseEntity.ok(buses);
    }

    @GetMapping("/trains")
    public ResponseEntity<List<Travel>> getTrains(
            @RequestParam String from,
            @RequestParam String to) {
        List<Travel> trains = travelService.getTrains(from, to);
        return ResponseEntity.ok(trains);
    }

    @PostMapping
    public ResponseEntity<Travel> createTravel(@RequestBody Travel travel) {
        return ResponseEntity.ok(travelService.createTravel(travel));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Travel> updateTravel(@PathVariable Long id, @RequestBody Travel travel) {
        travel.setId(id);
        return ResponseEntity.ok(travelService.updateTravel(travel));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTravel(@PathVariable Long id) {
        travelService.deleteTravel(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/seed")
    public ResponseEntity<?> seedTravelData() {
        travelService.seedTravelData();
        return ResponseEntity.ok(Map.of("message", "Travel data seeded successfully"));
    }
}
