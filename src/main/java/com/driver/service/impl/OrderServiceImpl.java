package com.driver.service.impl;

import com.driver.io.entity.OrderEntity;
import com.driver.io.repository.OrderRepository;
import com.driver.service.OrderService;
import com.driver.shared.dto.OrderDto;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    public OrderDto createOrder(OrderDto order) {
        OrderEntity orderEntity = new OrderEntity();

        // Convert items array to CSV
        orderEntity.setItems(order.getItems());

        orderEntity.setCost(order.getCost());
        orderEntity.setUserId(order.getUserId());
        orderEntity.setStatus(order.isStatus());
        orderEntity.setOrderId(UUID.randomUUID().toString());

        OrderEntity storedOrder = orderRepository.save(orderEntity);

        OrderDto returnValue = new OrderDto();
        BeanUtils.copyProperties(storedOrder, returnValue);
        return returnValue;
    }

    @Override
    public OrderDto getOrderById(String orderId) throws Exception {
        OrderEntity orderEntity = orderRepository.findByOrderId(orderId);
        if(orderEntity == null) throw new Exception("Order not found");

        OrderDto dto = new OrderDto();
        BeanUtils.copyProperties(orderEntity, dto);
        return dto;
    }

    @Override
    public OrderDto updateOrderDetails(String orderId, OrderDto order) throws Exception {
        OrderEntity orderEntity = orderRepository.findByOrderId(orderId);
        if(orderEntity == null) throw new Exception("Order not found");

        orderEntity.setItems(order.getItems());
        orderEntity.setCost(order.getCost());
        orderEntity.setStatus(order.isStatus());

        OrderEntity updatedOrder = orderRepository.save(orderEntity);

        OrderDto dto = new OrderDto();
        BeanUtils.copyProperties(updatedOrder, dto);
        return dto;
    }

    @Override
    public void deleteOrder(String orderId) throws Exception {
        OrderEntity orderEntity = orderRepository.findByOrderId(orderId);
        if(orderEntity == null) throw new Exception("Order not found");

        orderRepository.delete(orderEntity);
    }

    @Override
    public List<OrderDto> getOrders() {
        List<OrderDto> returnValue = new ArrayList<>();
        Iterable<OrderEntity> orders = orderRepository.findAll();

        for(OrderEntity entity : orders){
            OrderDto dto = new OrderDto();
            BeanUtils.copyProperties(entity, dto);
            returnValue.add(dto);
        }

        return returnValue;
    }
}
