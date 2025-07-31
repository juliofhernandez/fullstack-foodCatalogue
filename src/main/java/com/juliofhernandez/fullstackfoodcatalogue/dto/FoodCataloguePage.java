package com.juliofhernandez.fullstackfoodcatalogue.dto;

import com.juliofhernandez.fullstackfoodcatalogue.entity.FoodItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodCataloguePage {
    private List<FoodItem> foodItemList;
    private RestaurantDTO restaurantDTO;
}
