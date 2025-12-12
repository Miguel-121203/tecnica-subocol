package com.example.PruebaSubocol.application.usecase;

import com.example.PruebaSubocol.application.dto.CreateOrderRequest;
import com.example.PruebaSubocol.application.dto.OrderResponse;
import com.example.PruebaSubocol.application.service.MessagePublisher;
import com.example.PruebaSubocol.domain.model.Order;
import com.example.PruebaSubocol.domain.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateOrderUseCase {
    private final OrderRepository orderRepository;
    private final MessagePublisher messagePublisher;

    @Transactional
    public OrderResponse execute(CreateOrderRequest request, String userId) {
        log.info("Creating order for user: {}", userId);

        Order order = Order.builder()
                .productName(request.getProductName())
                .quantity(request.getQuantity())
                .totalAmount(request.getTotalAmount())
                .userId(userId)
                .build();
        order.markAsPending();

        Order savedOrder = orderRepository.save(order);
        log.info("Order created with ID: {}", savedOrder.getId());

        messagePublisher.publishOrderCreated(savedOrder);
        log.info("Order message published to SQS for order ID: {}", savedOrder.getId());

        return OrderResponse.fromDomain(savedOrder);
    }

}
