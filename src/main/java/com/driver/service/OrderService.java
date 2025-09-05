package com.driver.service;

import com.driver.shared.dto.OrderDto;
import java.util.List;

public interface OrderService {
	OrderDto createOrder(OrderDto order);
	OrderDto getOrderById(String orderId) throws Exception;
	OrderDto updateOrderDetails(String orderId, OrderDto order) throws Exception;
	void deleteOrder(String orderId) throws Exception;
	List<OrderDto> getOrders();
}
