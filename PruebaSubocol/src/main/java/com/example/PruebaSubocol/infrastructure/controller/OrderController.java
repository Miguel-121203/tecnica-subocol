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
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody CreateOrderRequest request,
            Authentication authentication) {
        String userId = authentication.getName();
        log.info("Creating order for user: {}", userId);
        OrderResponse response = createOrderUseCase.execute(request, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable Long id) {
        log.info("Fetching order: {}", id);
        OrderResponse response = getOrderUseCase.execute(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }

}
