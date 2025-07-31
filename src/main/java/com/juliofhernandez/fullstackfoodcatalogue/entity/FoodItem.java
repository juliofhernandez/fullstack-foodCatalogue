package com.juliofhernandez.fullstackfoodcatalogue.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String description;
    private boolean isVegetarian;
    private BigDecimal price;
    private int restaurantId;
    @Column(nullable = false, columnDefinition = "int default 0") // Default quantity to 0
    private int quantity;

}
