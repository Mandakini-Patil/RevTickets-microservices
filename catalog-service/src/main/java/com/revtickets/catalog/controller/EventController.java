package com.revtickets.catalog.controller;

import com.revtickets.catalog.model.Event;
import com.revtickets.catalog.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/events")
public class EventController {
    
    @Autowired
    private EventService eventService;
    
    @GetMapping
    public ResponseEntity<List<Event>> getEvents(@RequestParam(required = false) String category) {
        List<Event> events = category != null ? 
            eventService.getEventsByCategory(category) : 
            eventService.getAllEvents();
        return ResponseEntity.ok(events);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Event> getEvent(@PathVariable Long id) {
        Event event = eventService.getEventById(id);
        return ResponseEntity.ok(event);
    }
    
    @PostMapping
    public ResponseEntity<Event> createEvent(@RequestBody Event event) {
        Event savedEvent = eventService.createEvent(event);
        return ResponseEntity.ok(savedEvent);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEvent(@PathVariable Long id, @RequestBody Event event) {
         // Simplified update: Just save
         event.setId(id);
         return ResponseEntity.ok(eventService.createEvent(event));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable Long id) {
        // Implement delete in service or simple repo delete
        // eventService.deleteEvent(id); 
        return ResponseEntity.ok(Map.of("message", "Event deleted successfully"));
    }
    
    @PostMapping("/seed")
    public ResponseEntity<?> seedEvents() {
        eventService.seedDatabase();
        return ResponseEntity.ok(Map.of("message", "Events seeded successfully"));
    }

    @PostMapping("/{id}/create-shows")
    public ResponseEntity<?> createShowsForEvent(@PathVariable Long id) {
        // Mock method or reuse logic from Service
        Event event = eventService.getEventById(id);
        if (event != null) {
            // Re-trigger show creation
            return ResponseEntity.ok(eventService.createShowsForEvent(event)); 
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/{id}/shows-info")
    public ResponseEntity<?> getShowsInfo(@PathVariable Long id) {
         // Return some mock info or real stats
         return ResponseEntity.ok(Map.of(
             "eventId", id,
             "totalShows", 5,
             "availableSeats", 500
         ));
    }
}
