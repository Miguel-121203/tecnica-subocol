package com.example.PruebaSubocol.infrastructure.controller;

import com.example.PruebaSubocol.application.dto.CreateOrderRequest;
import com.example.PruebaSubocol.application.dto.OrderResponse;
import com.example.PruebaSubocol.application.usecase.CreateOrderUseCase;
import com.example.PruebaSubocol.application.usecase.GetOrderUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final CreateOrderUseCase createOrderUseCase;
    private final GetOrderUseCase getOrderUseCase;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody CreateOrderRequest createOrderRequest, Authentication authentication) {

        String userId = authentication.getName();
        log.info("received create order request form user: {}",userId);

        OrderResponse orderResponse = createOrderUseCase.execute(createOrderRequest,userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(orderResponse);
    }

    @GetMapping
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long userId){
        log.info("received get order request form user: {}",userId);

        OrderResponse response = getOrderUseCase.execute(userId);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
