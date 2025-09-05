package com.driver.service.impl;

import com.driver.io.entity.FoodEntity;
import com.driver.io.repository.FoodRepository;
import com.driver.service.FoodService;
import com.driver.shared.dto.FoodDto;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodRepository foodRepository;

    @Override
    public FoodDto createFood(FoodDto food) {
        FoodEntity foodEntity = new FoodEntity();
        BeanUtils.copyProperties(food, foodEntity);

        foodEntity.setFoodId(java.util.UUID.randomUUID().toString());
        FoodEntity storedFood = foodRepository.save(foodEntity);

        FoodDto returnValue = new FoodDto();
        BeanUtils.copyProperties(storedFood, returnValue);
        return returnValue;
    }

    @Override
    public FoodDto getFoodById(String foodId) throws Exception {
        FoodEntity foodEntity = foodRepository.findByFoodId(foodId);
        if (foodEntity == null) throw new Exception("Food not found");

        FoodDto returnValue = new FoodDto();
        BeanUtils.copyProperties(foodEntity, returnValue);
        return returnValue;
    }

    @Override
    public FoodDto updateFoodDetails(String foodId, FoodDto foodDetails) throws Exception {
        FoodEntity foodEntity = foodRepository.findByFoodId(foodId);
        if (foodEntity == null) throw new Exception("Food not found");

        foodEntity.setFoodName(foodDetails.getFoodName());
        foodEntity.setFoodCategory(foodDetails.getFoodCategory());
        foodEntity.setFoodPrice(foodDetails.getFoodPrice());

        FoodEntity updatedFood = foodRepository.save(foodEntity);

        FoodDto returnValue = new FoodDto();
        BeanUtils.copyProperties(updatedFood, returnValue);
        return returnValue;
    }

    @Override
    public void deleteFoodItem(String id) throws Exception {
        FoodEntity foodEntity = foodRepository.findByFoodId(id);
        if (foodEntity == null) throw new Exception("Food not found");

        foodRepository.delete(foodEntity);
    }

    @Override
    public List<FoodDto> getFoods() {
        List<FoodDto> returnValue = new ArrayList<>();
        Iterable<FoodEntity> foods = foodRepository.findAll();

        for (FoodEntity foodEntity : foods) {
            FoodDto dto = new FoodDto();
            BeanUtils.copyProperties(foodEntity, dto);
            returnValue.add(dto);
        }

        return returnValue;
    }
}
