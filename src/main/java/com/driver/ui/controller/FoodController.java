package com.driver.ui.controller;

import com.driver.model.request.FoodDetailsRequestModel;
import com.driver.model.response.FoodDetailsResponse;
import com.driver.model.response.OperationStatusModel;
import com.driver.model.response.RequestOperationName;
import com.driver.model.response.RequestOperationStatus;
import com.driver.service.FoodService;
import com.driver.shared.dto.FoodDto;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/foods")
public class FoodController {

	@Autowired
	private FoodService foodService;

	// Get single food by id
	@GetMapping("/{id}")
	public FoodDetailsResponse getFood(@PathVariable String id) throws Exception {
		FoodDto dto = foodService.getFoodById(id);
		FoodDetailsResponse response = new FoodDetailsResponse();
		BeanUtils.copyProperties(dto, response);
		return response;
	}

	// Create new food
	@PostMapping("/create")
	public FoodDetailsResponse createFood(@RequestBody FoodDetailsRequestModel foodDetails) {
		FoodDto dto = new FoodDto();
		BeanUtils.copyProperties(foodDetails, dto);

		FoodDto created = foodService.createFood(dto);

		FoodDetailsResponse response = new FoodDetailsResponse();
		BeanUtils.copyProperties(created, response);
		return response;
	}

	// Update existing food
	@PutMapping("/{id}")
	public FoodDetailsResponse updateFood(@PathVariable String id,
										  @RequestBody FoodDetailsRequestModel foodDetails) throws Exception {
		FoodDto dto = new FoodDto();
		BeanUtils.copyProperties(foodDetails, dto);

		FoodDto updated = foodService.updateFoodDetails(id, dto);

		FoodDetailsResponse response = new FoodDetailsResponse();
		BeanUtils.copyProperties(updated, response);
		return response;
	}

	// Delete food by id
	@DeleteMapping("/{id}")
	public OperationStatusModel deleteFood(@PathVariable String id) throws Exception {
		foodService.deleteFoodItem(id);

		OperationStatusModel status = new OperationStatusModel();
		status.setOperationName(RequestOperationName.DELETE.name());
		status.setOperationResult(RequestOperationStatus.SUCCESS.name());
		return status;
	}

	// Get all foods
	@GetMapping
	public List<FoodDetailsResponse> getFoods() {
		List<FoodDto> dtos = foodService.getFoods();
		return dtos.stream().map(dto -> {
			FoodDetailsResponse response = new FoodDetailsResponse();
			BeanUtils.copyProperties(dto, response);
			return response;
		}).collect(Collectors.toList());
	}
}
