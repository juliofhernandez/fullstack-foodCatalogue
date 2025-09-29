package com.juliofhernandez.fullstackfoodcatalogue.controller;

import com.juliofhernandez.fullstackfoodcatalogue.dto.FoodCataloguePage;
import com.juliofhernandez.fullstackfoodcatalogue.entity.FoodItem;
import com.juliofhernandez.fullstackfoodcatalogue.service.FoodCatalogueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/foodCatalogue")
@CrossOrigin // Allow cross-origin requests for this controller, e.g. from the frontend Angular application
public class FoodCatalogueController {

    private FoodCatalogueService foodCatalogueService;

    public FoodCatalogueController(FoodCatalogueService foodCatalogueService) {
        this.foodCatalogueService = foodCatalogueService;
    }

    @PostMapping("/addFoodItem")
    public ResponseEntity<FoodItem> addFoodItem(@RequestBody FoodItem foodItemDTO) {
        FoodItem foodItem = foodCatalogueService.addFoodItem(foodItemDTO);
        if (foodItem == null) {
            return ResponseEntity.badRequest().build(); // Return 400 Bad Request if the food item creation fails
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(foodItem);
    }

    @GetMapping("/getFoodCatalogue/{restaurantId}")
    public ResponseEntity<FoodCataloguePage> getFoodCatalogue(@PathVariable int restaurantId) {
        FoodCataloguePage foodCataloguePage = foodCatalogueService.getFoodCatalogue(restaurantId);
        if (foodCataloguePage == null || foodCataloguePage.getFoodItemList() == null || foodCataloguePage.getFoodItemList().isEmpty()) {
            return ResponseEntity.notFound().build(); // Return 404 Not Found if no food items are found
        }
        return ResponseEntity.ok(foodCataloguePage);
    }
}
