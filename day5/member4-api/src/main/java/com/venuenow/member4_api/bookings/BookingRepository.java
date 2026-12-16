package com.venuenow.member4_api.bookings;

import java.time.Instant;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("""
            SELECT COUNT(b) > 0 FROM Booking b
            WHERE b.venueId = :venueId
              AND b.startTime < :endTime
              AND b.endTime > :startTime
            """)
    boolean existsOverlappingBooking(
            @Param("venueId") Long venueId,
            @Param("startTime") Instant startTime,
            @Param("endTime") Instant endTime
    );

    List<Booking> findByCustomerIdOrderByCreatedAtDesc(Long customerId);
}
