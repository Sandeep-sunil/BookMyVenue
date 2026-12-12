
package com.venuenow.member3api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Venue name cannot be empty")
    private String venueName;

    @NotBlank(message = "Customer name cannot be empty")
    private String customerName;

    @Min(value = 1, message = "Hours must be at least 1")
    private Integer hours;

    @NotBlank(message = "Booking status cannot be empty")
    private String status;

    // Default constructor required by JPA
    public Booking() {
    }

    // Parameterized constructor
    public Booking(String venueName, String customerName,
                   Integer hours, String status) {

        this.venueName = venueName;
        this.customerName = customerName;
        this.hours = hours;
        this.status = status;
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public String getVenueName() {
        return venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Integer getHours() {
        return hours;
    }

    public void setHours(Integer hours) {
        this.hours = hours;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
