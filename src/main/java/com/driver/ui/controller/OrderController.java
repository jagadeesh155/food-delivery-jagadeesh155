package com.driver.ui.controller;

import com.driver.model.request.OrderDetailsRequestModel;
import com.driver.model.response.OrderDetailsResponse;
import com.driver.model.response.OperationStatusModel;
import com.driver.model.response.RequestOperationName;
import com.driver.model.response.RequestOperationStatus;
import com.driver.service.OrderService;
import com.driver.shared.dto.OrderDto;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;

	@GetMapping("/{id}")
	public OrderDetailsResponse getOrder(@PathVariable String id) throws Exception {
		OrderDto dto = orderService.getOrderById(id);
		OrderDetailsResponse response = new OrderDetailsResponse();
		BeanUtils.copyProperties(dto, response);
		return response;
	}

	@PostMapping
	public OrderDetailsResponse createOrder(@RequestBody OrderDetailsRequestModel request) {
		OrderDto dto = new OrderDto();
		dto.setUserId(request.getUserId());
		dto.setCost(request.getCost());
		dto.setItems(String.join(",", request.getItems())); // convert array to CSV
		dto.setStatus(true);

		OrderDto created = orderService.createOrder(dto);

		OrderDetailsResponse response = new OrderDetailsResponse();
		BeanUtils.copyProperties(created, response);
		return response;
	}

	@PutMapping("/{id}")
	public OrderDetailsResponse updateOrder(@PathVariable String id, @RequestBody OrderDetailsRequestModel request) throws Exception {
		OrderDto dto = new OrderDto();
		dto.setCost(request.getCost());
		dto.setItems(String.join(",", request.getItems()));
		dto.setUserId(request.getUserId());
		dto.setStatus(true);

		OrderDto updated = orderService.updateOrderDetails(id, dto);

		OrderDetailsResponse response = new OrderDetailsResponse();
		BeanUtils.copyProperties(updated, response);
		return response;
	}

	@DeleteMapping("/{id}")
	public OperationStatusModel deleteOrder(@PathVariable String id) throws Exception {
		orderService.deleteOrder(id);
		OperationStatusModel status = new OperationStatusModel();
		status.setOperationName(RequestOperationName.DELETE.name());
		status.setOperationResult(RequestOperationStatus.SUCCESS.name());
		return status;
	}

	@GetMapping
	public List<OrderDetailsResponse> getAllOrders() {
		List<OrderDto> orders = orderService.getOrders();
		return orders.stream().map(dto -> {
			OrderDetailsResponse response = new OrderDetailsResponse();
			BeanUtils.copyProperties(dto, response);
			return response;
		}).collect(Collectors.toList());
	}
}
