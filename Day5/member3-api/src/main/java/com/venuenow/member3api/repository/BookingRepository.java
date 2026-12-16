
package com.venuenow.member3api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.venuenow.member3api.entity.Booking;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {

}
