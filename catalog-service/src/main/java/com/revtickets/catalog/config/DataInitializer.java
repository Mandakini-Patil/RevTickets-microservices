package com.revtickets.catalog.config;

import com.revtickets.catalog.model.Event;
import com.revtickets.catalog.model.Travel;
import com.revtickets.catalog.repository.EventRepository;
import com.revtickets.catalog.repository.TravelRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(EventRepository eventRepository, TravelRepository travelRepository) {
        return args -> {
            if (eventRepository.count() == 0) {
                // Movies
                Event movie1 = new Event();
                movie1.setTitle("Avatar: The Way of Water");
                movie1.setDescription("Jake Sully lives with his newfound family formed on the extrasolar moon Pandora.");
                movie1.setCategory("movie");
                movie1.setImageUrl("https://upload.wikimedia.org/wikipedia/en/5/54/Avatar_The_Way_of_Water_poster.jpg");
                movie1.setRating(4.8);
                movie1.setGenres(Arrays.asList("Sci-Fi", "Action", "Adventure"));
                movie1.setPrice(15.99);
                movie1.setDuration(192);
                movie1.setLanguage("English");
                movie1.setFormat("IMAX 3D");
                movie1.setIsNewRelease(true);
                eventRepository.save(movie1);

                Event movie2 = new Event();
                movie2.setTitle("Oppenheimer");
                movie2.setDescription("The story of American scientist J. Robert Oppenheimer and his role in the development of the atomic bomb.");
                movie2.setCategory("movie");
                movie2.setImageUrl("https://upload.wikimedia.org/wikipedia/en/4/4a/Oppenheimer_%28film%29.jpg");
                movie2.setRating(4.9);
                movie2.setGenres(Arrays.asList("Biography", "Drama", "History"));
                movie2.setPrice(12.99);
                movie2.setDuration(180);
                movie2.setLanguage("English");
                movie2.setFormat("2D");
                movie2.setIsNewRelease(true);
                eventRepository.save(movie2);

                Event movie3 = new Event();
                movie3.setTitle("Spider-Man: Across the Spider-Verse");
                movie3.setDescription("Miles Morales catapults across the Multiverse, where he encounters a team of Spider-People charged with protecting its very existence.");
                movie3.setCategory("movie");
                movie3.setImageUrl("https://upload.wikimedia.org/wikipedia/en/b/b4/Spider-Man-_Across_the_Spider-Verse_poster.jpg");
                movie3.setRating(4.9);
                movie3.setGenres(Arrays.asList("Animation", "Action", "Adventure"));
                movie3.setPrice(14.99);
                movie3.setDuration(140);
                movie3.setLanguage("English, Spanish");
                movie3.setFormat("2D");
                movie3.setIsNewRelease(true);
                eventRepository.save(movie3);

                 Event movie4 = new Event();
                movie4.setTitle("Leo");
                movie4.setDescription("Parthiban is a mild-mannered cafe owner in Kashmir, who fends off a gang of murderous thugs and gains attention from a drug cartel claiming he was once part of them.");
                movie4.setCategory("movie");
                movie4.setImageUrl("https://upload.wikimedia.org/wikipedia/en/7/71/Leo_poster.jpg");
                movie4.setRating(4.7);
                movie4.setGenres(Arrays.asList("Action", "Drama", "Thriller"));
                movie4.setPrice(13.99);
                movie4.setDuration(164);
                movie4.setLanguage("Tamil");
                movie4.setFormat("2D");
                movie4.setIsNewRelease(false);
                eventRepository.save(movie4);

                Event movie5 = new Event();
                movie5.setTitle("Salaar: Part 1 - Ceasefire");
                movie5.setDescription("A gang leader tries to keep a promise made to his dying friend and takes on the other criminal gangs.");
                movie5.setCategory("movie");
                movie5.setImageUrl("https://upload.wikimedia.org/wikipedia/en/a/ad/Salaar_Part_1_%E2%80%93_Ceasefire_poster.jpg");
                movie5.setRating(4.6);
                movie5.setGenres(Arrays.asList("Action", "Drama"));
                movie5.setPrice(14.50);
                movie5.setDuration(175);
                movie5.setLanguage("Telugu");
                movie5.setFormat("2D");
                movie5.setIsNewRelease(true);
                eventRepository.save(movie5);


                // Concerts
                Event concert1 = new Event();
                concert1.setTitle("Coldplay: Music of the Spheres");
                concert1.setDescription("Experience the magic of Coldplay live.");
                concert1.setCategory("concert");
                concert1.setImageUrl("https://upload.wikimedia.org/wikipedia/en/6/6b/Coldplay_-_Music_of_the_Spheres.png");
                concert1.setRating(4.9);
                concert1.setLocation("Wembley Stadium, London");
                concert1.setEventDate("2024-06-15 20:00:00");
                concert1.setPrice(89.99);
                concert1.setSeats(50000);
                eventRepository.save(concert1);

                Event concert2 = new Event();
                concert2.setTitle("Taylor Swift: The Eras Tour");
                concert2.setDescription("The Eras Tour is the ongoing sixth headlining concert tour by American singer-songwriter Taylor Swift.");
                concert2.setCategory("concert");
                concert2.setImageUrl("https://upload.wikimedia.org/wikipedia/en/0/07/Taylor_Swift_The_Eras_Tour_poster.png");
                concert2.setRating(5.0);
                concert2.setLocation("SoFi Stadium, LA");
                concert2.setEventDate("2024-07-20 19:30:00");
                concert2.setPrice(150.00);
                concert2.setSeats(70000);
                eventRepository.save(concert2);

                // Events
                Event event1 = new Event();
                event1.setTitle("TechCrunch Disrupt 2024");
                event1.setDescription("The world's leading authority in debuting revolutionary startups.");
                event1.setCategory("event");
                event1.setImageUrl("https://techcrunch.com/wp-content/uploads/2023/06/Disrupt-2023-Twitter-Card.jpg");
                event1.setLocation("Moscone Center, SF");
                event1.setEventDate("2024-09-10 09:00:00");
                event1.setPrice(299.99);
                event1.setIndustry("Technology");
                event1.setSpeakers(50);
                eventRepository.save(event1);

            }

            if (travelRepository.count() == 0) {
                // Flights
                Travel flight1 = new Travel();
                flight1.setType("flight");
                flight1.setOperator("IndiGo");
                flight1.setVehicleNumber("6E-505");
                flight1.setDeparture("Mumbai");
                flight1.setArrival("Delhi");
                flight1.setDepartureTime("10:00 AM");
                flight1.setArrivalTime("12:15 PM");
                flight1.setDuration("2h 15m");
                flight1.setPrice(4500.0);
                flight1.setAvailableSeats(120);
                flight1.setRating(4.2);
                flight1.setAmenities(new String[]{"Meal", "WiFi"});
                travelRepository.save(flight1);

                Travel flight2 = new Travel();
                flight2.setType("flight");
                flight2.setOperator("Air India");
                flight2.setVehicleNumber("AI-888");
                flight2.setDeparture("Hyderabad");
                flight2.setArrival("Bangalore");
                flight2.setDepartureTime("06:00 PM");
                flight2.setArrivalTime("07:15 PM");
                flight2.setDuration("1h 15m");
                flight2.setPrice(3200.0);
                flight2.setAvailableSeats(80);
                flight2.setRating(4.0);
                flight2.setAmenities(new String[]{"Meal", "Extra Legroom"});
                travelRepository.save(flight2);

                // Buses
                Travel bus1 = new Travel();
                bus1.setType("bus");
                bus1.setOperator("Orange Travels");
                bus1.setVehicleNumber("TS09UA1234");
                bus1.setDeparture("Hyderabad");
                bus1.setArrival("Vijayawada");
                bus1.setDepartureTime("10:00 PM");
                bus1.setArrivalTime("04:00 AM");
                bus1.setDuration("6h 00m");
                bus1.setPrice(850.0);
                bus1.setAvailableSeats(30);
                bus1.setRating(4.5);
                bus1.setAmenities(new String[]{"AC", "Sleeper", "Charging Point", "Water Bottle"});
                travelRepository.save(bus1);

                Travel bus2 = new Travel();
                bus2.setType("bus");
                bus2.setOperator("Jabbar Travels");
                bus2.setVehicleNumber("KA01F9876");
                bus2.setDeparture("Bangalore");
                bus2.setArrival("Mumbai");
                bus2.setDepartureTime("04:00 PM");
                bus2.setArrivalTime("09:00 AM");
                bus2.setDuration("17h 00m");
                bus2.setPrice(1200.0);
                bus2.setAvailableSeats(25);
                bus2.setRating(4.1);
                bus2.setAmenities(new String[]{"AC", "Semi-Sleeper", "WiFi"});
                travelRepository.save(bus2);

                // Trains
                Travel train1 = new Travel();
                train1.setType("train");
                train1.setOperator("Indian Railways");
                train1.setVehicleNumber("12723 (Telangana Exp)");
                train1.setDeparture("Hyderabad");
                train1.setArrival("New Delhi");
                train1.setDepartureTime("06:00 AM");
                train1.setArrivalTime("08:30 AM"); // Next Day
                train1.setDuration("26h 30m");
                train1.setPrice(1850.0);
                train1.setAvailableSeats(200);
                train1.setRating(4.3);
                train1.setAmenities(new String[]{"Pantry", "Bedding"});
                travelRepository.save(train1);

                Travel train2 = new Travel();
                train2.setType("train");
                train2.setOperator("Indian Railways");
                train2.setVehicleNumber("20902 (Vande Bharat)");
                train2.setDeparture("Mumbai");
                train2.setArrival("Gandhinagar");
                train2.setDepartureTime("06:10 AM");
                train2.setArrivalTime("12:30 PM");
                train2.setDuration("6h 20m");
                train2.setPrice(1400.0);
                train2.setAvailableSeats(450);
                train2.setRating(4.7);
                train2.setAmenities(new String[]{"WiFi", "Food", "AC"});
                travelRepository.save(train2);
            }
        };
    }
}
