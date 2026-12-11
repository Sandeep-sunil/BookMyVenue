
package com.venuenow.member4_api.bookings;

import java.time.Instant;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        // Rule 1: Check valid times (endTime must be strictly after startTime)
        if (booking.getStartTime() == null
                || booking.getEndTime() == null
                || !booking.getEndTime().isAfter(booking.getStartTime())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        // Rule 2: Check for overlapping bookings on the same venue
        boolean hasOverlap = bookingRepository.existsOverlappingBooking(
                booking.getVenueId(),
                booking.getStartTime(),
                booking.getEndTime()
        );
        if (hasOverlap) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // Rule 3: Ensure default status and timestamp, then save
        booking.setStatus(BookingStatus.PENDING);
        booking.setCreatedAt(Instant.now());

        Booking savedBooking = bookingRepository.save(booking);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBooking);
    }
}
