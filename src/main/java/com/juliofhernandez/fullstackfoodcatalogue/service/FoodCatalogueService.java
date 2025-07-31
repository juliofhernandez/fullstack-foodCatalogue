package com.juliofhernandez.fullstackfoodcatalogue.service;

import com.juliofhernandez.fullstackfoodcatalogue.dto.FoodCataloguePage;
import com.juliofhernandez.fullstackfoodcatalogue.dto.RestaurantDTO;
import com.juliofhernandez.fullstackfoodcatalogue.entity.FoodItem;
import com.juliofhernandez.fullstackfoodcatalogue.mapper.FoodItemMapper;
import com.juliofhernandez.fullstackfoodcatalogue.repo.FoodItemRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class FoodCatalogueService {

    private FoodItemRepo foodItemRepo;
    private RestTemplate restTemplate;

    public FoodCatalogueService(FoodItemRepo foodItemRepo, RestTemplate restTemplate) {
        this.foodItemRepo = foodItemRepo;
        this.restTemplate = restTemplate;
    }

    public FoodItem addFoodItem(FoodItem foodItemDTO) {
        FoodItem foodItem = FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(foodItemDTO);
        FoodItem savedFoodItem = foodItemRepo.save(foodItem);
        return FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDTO(savedFoodItem);
    }

    public FoodCataloguePage getFoodCatalogue(int restaurantId) {
        //Get all food items for the given restaurant
        List<FoodItem> foodItemList = fecthFoodItemsByRestaurantId(restaurantId);
        //Get restaurant details
        RestaurantDTO restaurantDTO = fetchRestaurantDetails(restaurantId);
        //Return a new FoodCataloguePage object
        return new FoodCataloguePage(foodItemList, restaurantDTO);
    }

    private List<FoodItem> fecthFoodItemsByRestaurantId(int restaurantId) {
        List<FoodItem> foodItemList = foodItemRepo.findByRestaurantId(restaurantId);
        if (foodItemList == null || foodItemList.isEmpty()) {
            return List.of(); // Return an empty list if no food items are found
        }
        return foodItemList;
    }

    // Fetch restaurant details from the restaurant service
    private RestaurantDTO fetchRestaurantDetails(int restaurantId) {
        String restaurantServiceUrl = "http://FULLSTACK-RESTAURANTLISTING/restaurant/getRestaurantById/" + restaurantId;
        RestaurantDTO restaurantDTO = restTemplate.getForObject(restaurantServiceUrl, RestaurantDTO.class);
        if (restaurantDTO == null) {
            throw new RuntimeException("Restaurant not found with ID: " + restaurantId);
        }
        return restaurantDTO;
    }

}
