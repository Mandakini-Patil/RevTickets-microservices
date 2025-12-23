package com.revtickets.catalog.service;

import com.revtickets.catalog.exception.EventNotFoundException;
import com.revtickets.catalog.model.Event;
import com.revtickets.catalog.model.Show;
import com.revtickets.catalog.model.Theater;
import com.revtickets.catalog.repository.EventRepository;
import com.revtickets.catalog.repository.ShowRepository;
import com.revtickets.catalog.repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService {
    
    @Autowired
    private EventRepository eventRepository;
    
    @Autowired
    private ShowRepository showRepository;
    
    @Autowired
    private TheaterRepository theaterRepository;
    
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }
    
    public List<Event> getEventsByCategory(String category) {
        return eventRepository.findByCategoryIgnoreCase(category);
    }
    
    public Event getEventById(Long id) {
        return eventRepository.findById(id)
            .orElseThrow(() -> new EventNotFoundException("Event not found with id: " + id));
    }
    
    public Event createEvent(Event event) {
        Event savedEvent = eventRepository.save(event);
        if ("movie".equalsIgnoreCase(event.getCategory()) || "concert".equalsIgnoreCase(event.getCategory())) {
            createShowsForEvent(savedEvent);
        }
        return savedEvent;
    }
    
    public java.util.Map<String, Object> createShowsForEvent(Event event) {
        String[] dates = {
            LocalDate.now().plusDays(1).toString(),
            LocalDate.now().plusDays(2).toString(),
            LocalDate.now().plusDays(3).toString()
        };
        String[] times = {"5:00 PM", "7:00 PM", "9:00 PM"};

        int createdCount = 0;
        java.util.Set<String> affectedTheaters = new java.util.HashSet<>();

        if ("movie".equalsIgnoreCase(event.getCategory())) {
            List<Theater> theaters = theaterRepository.findByIsActiveTrue();
            if (theaters.isEmpty()) {
                return java.util.Collections.emptyMap();
            }

            List<Show> existingShows = showRepository.findByEventId(event.getId());
            java.util.Set<String> existingTheaterNames = existingShows.stream()
                .map(Show::getTheater)
                .collect(Collectors.toSet());
            
            // Add existing theaters to the report
            affectedTheaters.addAll(existingTheaterNames);

            List<Show> newShows = new ArrayList<>();
            for (Theater theater : theaters) {
                if (existingTheaterNames.contains(theater.getName())) continue;

                for (String date : dates) {
                    for (String time : times) {
                        Show show = new Show();
                        show.setEventId(event.getId());
                        show.setMovieId(event.getId());
                        show.setShowDate(date);
                        show.setShowTime(time);
                        show.setTotalSeats(100);
                        show.setAvailableSeats(100);
                        show.setPrice(event.getPrice());
                        show.setTheater(theater.getName());
                        newShows.add(show);
                    }
                }
                affectedTheaters.add(theater.getName());
            }
            if (!newShows.isEmpty()) {
                showRepository.saveAll(newShows);
                createdCount = newShows.size();
                System.out.println("Created " + newShows.size() + " new shows for MOVIE: " + event.getTitle());
            }

        } else if ("concert".equalsIgnoreCase(event.getCategory())) {
            // Concerts: Only at specific location
            String venue = event.getLocation() != null && !event.getLocation().isEmpty() 
                           ? event.getLocation() 
                           : "Main Stadium"; // Default fallback

            List<Show> existingShows = showRepository.findByEventId(event.getId());
            
            // Self-healing: Remove shows that are NOT at the correct venue
            List<Show> invalidShows = existingShows.stream()
                .filter(s -> !venue.equalsIgnoreCase(s.getTheater()))
                .collect(Collectors.toList());
            
            if (!invalidShows.isEmpty()) {
                showRepository.deleteAll(invalidShows);
                System.out.println("Removed " + invalidShows.size() + " invalid shows for CONCERT: " + event.getTitle());
                existingShows.removeAll(invalidShows);
            }

            // check if we have shows for the correct venue
            boolean hasVenueShows = existingShows.stream()
                .anyMatch(s -> venue.equalsIgnoreCase(s.getTheater()));

            if (!hasVenueShows) {
                List<Show> newShows = new ArrayList<>();
                for (String date : dates) {
                    for (String time : times) {
                        Show show = new Show();
                        show.setEventId(event.getId());
                        // No movieId for concerts
                        show.setShowDate(date);
                        show.setShowTime(time);
                        show.setTotalSeats(5000); 
                        show.setAvailableSeats(5000);
                        show.setPrice(event.getPrice());
                        show.setTheater(venue);
                        newShows.add(show);
                    }
                }
                showRepository.saveAll(newShows);
                createdCount = newShows.size();
                affectedTheaters.add(venue);
                System.out.println("Created " + newShows.size() + " new shows for CONCERT: " + event.getTitle() + " at " + venue);
            } else {
                affectedTheaters.add(venue);
            }
        }
        
        java.util.Map<String, Object> result = new java.util.HashMap<>();
        result.put("message", "Shows regenerated successfully");
        result.put("totalShows", createdCount);
        result.put("theaters", affectedTheaters);
        return result;
    }
    
    public Event updateEvent(Event event) {
        if (!eventRepository.existsById(event.getId())) {
            throw new EventNotFoundException("Event not found with id: " + event.getId());
        }
        Event updatedEvent = eventRepository.save(event);
        if ("movie".equalsIgnoreCase(event.getCategory()) || "concert".equalsIgnoreCase(event.getCategory())) {
            List<Show> existingShows = showRepository.findByEventId(event.getId());
            if (existingShows.isEmpty()) {
                createShowsForEvent(updatedEvent);
            }
        }
        return updatedEvent;
    }
    
    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new EventNotFoundException("Event not found with id: " + id);
        }
        eventRepository.deleteById(id);
    }
    
    public List<Event> searchEvents(String query, String category) {
        List<Event> events = category != null ? getEventsByCategory(category) : getAllEvents();
        String lowerQuery = query.toLowerCase();
        return events.stream()
            .filter(event -> (event.getTitle() != null && event.getTitle().toLowerCase().contains(lowerQuery)) ||
                           (event.getDescription() != null && event.getDescription().toLowerCase().contains(lowerQuery)))
            .collect(Collectors.toList());
    }
    
    public List<Event> filterMovies(String language, Double minRating) {
        List<Event> movies = getEventsByCategory("movie");
        return movies.stream()
            .filter(movie -> (language == null || language.equals(movie.getLanguage())) &&
                           (minRating == null || (movie.getRating() != null && movie.getRating() >= minRating)))
            .collect(Collectors.toList());
    }
    
    public void seedTheaters() {
        theaterRepository.deleteAll();
        List<Theater> theaters = Arrays.asList(
            new Theater("PVR Cinemas", "Forum Mall", "Bangalore"),
            new Theater("INOX", "Mantri Square", "Bangalore"),
            new Theater("Cinepolis", "Orion Mall", "Bangalore"),
            new Theater("IMAX", "VR Bengaluru", "Bangalore")
        );
        theaterRepository.saveAll(theaters);
    }

    public void seedDatabase() {
        eventRepository.deleteAll();
        seedTheaters();
        
        Event movie1 = new Event();
        movie1.setTitle("Inception");
        movie1.setDescription("A thief who steals corporate secrets through dream-sharing technology.");
        movie1.setCategory("movie");
        movie1.setPrice(250.0);
        movie1.setRating(8.8);
        movie1.setDuration(148);
        movie1.setLanguage("English");
        
        Event movie2 = new Event();
        movie2.setTitle("Interstellar");
        movie2.setDescription("A team of explorers travel through a wormhole in space in an attempt to ensure humanity's survival.");
        movie2.setCategory("movie");
        movie2.setPrice(300.0);
        movie2.setRating(8.6);
        movie2.setDuration(169);
        movie2.setLanguage("English");

        createEvent(movie1);
        createEvent(movie2);
    }
}
