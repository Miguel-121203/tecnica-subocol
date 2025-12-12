package com.example.PruebaSubocol.application.usecase;

import com.example.PruebaSubocol.application.dto.OrderResponse;
import com.example.PruebaSubocol.domain.model.Order;
import com.example.PruebaSubocol.domain.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class GetOrderUseCase {

    private final OrderRepository orderRepository;

    public OrderResponse execute (Long orderId){

        log.info("Fetching order with ID: {}", orderId);
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found whit id : " + orderId));

        return OrderResponse.fromDomain(order);
    }
}
