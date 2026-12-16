
package com.venuenow.bookmyvenue.search;

public class VenueResponse {

    private Long id;
    private String name;
    private String city;
    private String category;
    private Integer capacity;
    private Integer pricePerHour;
    private String facilities;

    // Constructor
    public VenueResponse(
            Long id,
            String name,
            String city,
            String category,
            Integer capacity,
            Integer pricePerHour,
            String facilities) {

        this.id = id;
        this.name = name;
        this.city = city;
        this.category = category;
        this.capacity = capacity;
        this.pricePerHour = pricePerHour;
        this.facilities = facilities;
    }

    // Getters

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getCategory() {
        return category;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public Integer getPricePerHour() {
        return pricePerHour;
    }

    public String getFacilities() {
        return facilities;
    }
}
