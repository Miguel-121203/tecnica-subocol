package com.example.PruebaSubocol.application.usecase;

import com.example.PruebaSubocol.application.dto.OrderResponse;
import com.example.PruebaSubocol.domain.model.Order;
import com.example.PruebaSubocol.domain.repository.OrderRepository;
import com.example.PruebaSubocol.infrastructure.exception.ApiException;
import com.example.PruebaSubocol.infrastructure.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class GetOrderUseCase {

    private final OrderRepository orderRepository;

    public OrderResponse execute(Long orderId) {
        return orderRepository.findById(orderId)
                .map(OrderResponse::fromDomain)
                .orElseThrow(() -> new ApiException(
                        ErrorCode.ORDER_NOT_FOUND,
                        "Order ID: " + orderId));
    }
}
