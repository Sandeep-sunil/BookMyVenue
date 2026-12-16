
package com.venuenow.bookmyvenue.search;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/venues")
public class SearchController {

    // Temporary hard-coded venue data
    private final List<VenueResponse> venues = List.of(

        new VenueResponse(
            1L,
            "Grand Palace Hall",
            "Kottayam",
            "AUDITORIUM",
            500,
            2500,
            "AC, Parking, Stage"
        ),

        new VenueResponse(
            2L,
            "City Auditorium",
            "Ernakulam",
            "AUDITORIUM",
            800,
            3000,
            "AC, Projector, Stage"
        ),

        new VenueResponse(
            3L,
            "Tech Conference Room",
            "Kochi",
            "CONFERENCE_ROOM",
            100,
            1500,
            "Wi-Fi, AC, Projector"
        ),

        new VenueResponse(
            4L,
            "Royal Wedding Hall",
            "Kottayam",
            "WEDDING_HALL",
            1000,
            5000,
            "AC, Parking, Dining"
        ),

        new VenueResponse(
            5L,
            "Green Valley Convention Centre",
            "Thrissur",
            "CONVENTION_CENTRE",
            700,
            4000,
            "AC, Parking, Stage, Wi-Fi"
        )
    );

    // GET: Return all venues
    @GetMapping
    public ResponseEntity<List<VenueResponse>> getAllVenues() {

        return ResponseEntity.ok(venues);
    }

    // GET: Return one venue using its ID
    @GetMapping("/{id}")
    public ResponseEntity<VenueResponse> getVenueById(
            @PathVariable Long id) {

        Optional<VenueResponse> venue = venues.stream()
                .filter(v -> v.getId().equals(id))
                .findFirst();

        if (venue.isPresent()) {
            return ResponseEntity.ok(venue.get());
        }

        return ResponseEntity.notFound().build();
    }
}
