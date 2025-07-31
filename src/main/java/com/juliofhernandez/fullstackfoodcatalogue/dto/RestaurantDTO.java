package com.juliofhernandez.fullstackfoodcatalogue.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RestaurantDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Generated value will be auto-incremented by the database when a new restaurant is added
    private int id;
    private String name;
    private String address;
    private String city;
    private String restaurantDescription;
}
