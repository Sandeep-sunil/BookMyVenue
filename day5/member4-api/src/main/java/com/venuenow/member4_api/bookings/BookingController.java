package com.venuenow.member4_api.bookings;

import java.time.Instant;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    private final BookingRepository bookingRepository;

    public BookingController(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody Booking booking) {
        if (booking.getVenueId() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Venue ID is required.");
        }

        if (booking.getStartTime() == null
                || booking.getEndTime() == null
                || !booking.getEndTime().isAfter(booking.getStartTime())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("End time must be after start time.");
        }

        boolean hasOverlap = bookingRepository.existsOverlappingBooking(
                booking.getVenueId(),
                booking.getStartTime(),
                booking.getEndTime()
        );
        if (hasOverlap) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        booking.setStatus(BookingStatus.PENDING);
        booking.setCreatedAt(Instant.now());

        Booking savedBooking = bookingRepository.save(booking);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBooking);
    }

    @GetMapping("/me")
    public ResponseEntity<List<Booking>> getMyBookings(@RequestParam Long customerId) {
        List<Booking> bookings = bookingRepository.findByCustomerIdOrderByCreatedAtDesc(customerId);
        return ResponseEntity.ok(bookings);
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<?> cancelBooking(@PathVariable Long id) {
        return bookingRepository.findById(id).map(booking -> {
            BookingStatus currentStatus = booking.getStatus();
            if (currentStatus == BookingStatus.PENDING || currentStatus == BookingStatus.CONFIRMED) {
                booking.setStatus(BookingStatus.CANCELLED);
                bookingRepository.save(booking);
                return ResponseEntity.ok(booking);
            } else {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body("Cannot cancel booking in status: " + currentStatus);
            }
        }).orElse(ResponseEntity.notFound().build());
    }
}
