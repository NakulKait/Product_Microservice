package com.techie.microservice.order_service.controller;

import com.techie.microservice.order_service.dto.CreateOrderDto;
import com.techie.microservice.order_service.dto.GetOrdersDto;
import com.techie.microservice.order_service.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.techie.microservice.order_service.service.OrderService;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping("/createOrder")
    public Order createOrder(@RequestBody CreateOrderDto createOrderDto){
    return  orderService.createOrder(createOrderDto);
    }

    @GetMapping("/getOrder")
    public List<GetOrdersDto> getOrdersDtoList(){
        return orderService.getOrders();
    }
}
