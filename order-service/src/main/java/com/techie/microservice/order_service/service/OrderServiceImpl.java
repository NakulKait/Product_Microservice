package com.techie.microservice.order_service.service;

import com.techie.microservice.order_service.dto.CreateOrderDto;
import com.techie.microservice.order_service.dto.GetOrdersDto;
import com.techie.microservice.order_service.model.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.techie.microservice.order_service.repository.OrderRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;
    @Override
    public Order createOrder(CreateOrderDto createOrderDto) {
        Order order = new Order();
        order.setPrice(createOrderDto.getPrice());
        order.setOrderNumber(createOrderDto.getOrderNumber());
        order.setQuantiy(createOrderDto.getQuantiy());
        order.setSkuCode(createOrderDto.getSkuCode());
        orderRepository.save(order);
        return order;
    }

    @Override
    public List<GetOrdersDto> getOrders() {
        List<Order> orderList = orderRepository.findAll();
        List<GetOrdersDto> getOrdersDto = new ArrayList<>();

        for (Order order : orderList) {
            GetOrdersDto dto = new GetOrdersDto();

            dto.setOrderNumber(order.getOrderNumber());
            dto.setPrice(order.getPrice());
            dto.setQuantiy(order.getQuantiy());
            dto.setSkuCode(order.getSkuCode());
            dto.setId(order.getId());

            getOrdersDto.add(dto);
        }
        return getOrdersDto;
    }
}
