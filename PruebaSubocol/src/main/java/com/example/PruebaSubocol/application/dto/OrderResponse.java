package com.example.PruebaSubocol.application.dto;

import com.example.PruebaSubocol.domain.model.Order;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderResponse {

    private Long id;
    private String productName;
    private Integer quantity;
    private Double totalAmount;
    private String status;
    private String userId;
    private LocalDateTime createdAt;

    public static OrderResponse fromDomain(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .productName(order.getProductName())
                .quantity(order.getQuantity())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus().name())
                .userId(order.getUserId())
                .createdAt(order.getCreatedAt())
                .build();
    }

}
