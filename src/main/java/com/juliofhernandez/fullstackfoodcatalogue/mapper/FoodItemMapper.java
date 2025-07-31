package com.juliofhernandez.fullstackfoodcatalogue.mapper;

import com.juliofhernandez.fullstackfoodcatalogue.entity.FoodItem;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FoodItemMapper {

    FoodItemMapper INSTANCE = Mappers.getMapper(FoodItemMapper.class);

    FoodItem mapFoodItemToFoodItemDTO(FoodItem foodItemDTO);
    FoodItem mapFoodItemDTOToFoodItem(FoodItem foodItem);
}
