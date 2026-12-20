package com.ecomm_evomanex.microservices.order_service.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ecomm_evomanex.microservices.order_service.dto.OrderRequestDTO;
import com.ecomm_evomanex.microservices.order_service.model.Order;
import com.ecomm_evomanex.microservices.order_service.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    
    private final OrderRepository orderRepository;

    public void placeOrder(OrderRequestDTO orderRequestDTO){
        // map OrderRequestDTO to Order Object
        Order order = new Order();
        order.setOrderNumber(UUID.randomUUID().toString());
        order.setSkuCode(orderRequestDTO.skuCode());
        order.setPrice(orderRequestDTO.price());
        order.setQuantity(orderRequestDTO.quantity());
        
        orderRepository.save(order);
        //save order to OrderRepository

    }

}
