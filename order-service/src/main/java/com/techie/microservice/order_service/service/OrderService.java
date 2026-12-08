package com.techie.microservice.order_service.service;

import com.techie.microservice.order_service.dto.CreateOrderDto;
import com.techie.microservice.order_service.dto.GetOrdersDto;
import com.techie.microservice.order_service.model.Order;

import java.util.List;

public interface OrderService {
    public Order createOrder(CreateOrderDto createOrderDto);
    public List<GetOrdersDto> getOrders();
}
