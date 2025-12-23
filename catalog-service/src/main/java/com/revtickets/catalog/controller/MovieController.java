package com.revtickets.catalog.controller;

import com.revtickets.catalog.model.Event;
import com.revtickets.catalog.model.Show;
import com.revtickets.catalog.service.EventService;
import com.revtickets.catalog.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    @Autowired
    private EventService eventService;
    
    @Autowired
    private ShowService showService;

    @GetMapping
    public ResponseEntity<List<Event>> getAllMovies() {
        List<Event> movies = eventService.getEventsByCategory("movie");
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getMovieById(@PathVariable Long id) {
        Event movie = eventService.getEventById(id);
        return ResponseEntity.ok(movie);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Event>> searchMovies(@RequestParam String q) {
        List<Event> movies = eventService.searchEvents(q, "movie");
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Event>> filterMovies(
            @RequestParam(required = false) String language,
            @RequestParam(required = false) Double minRating) {
        List<Event> movies = eventService.filterMovies(language, minRating);
        return ResponseEntity.ok(movies);
    }
    
    @GetMapping("/{id}/shows")
    public ResponseEntity<List<Show>> getShowsByMovieId(@PathVariable Long id) {
        List<Show> shows = showService.getShowsByMovieId(id);
        return ResponseEntity.ok(shows);
    }
}
