package com.example.PruebaSubocol.infrastructure.adapter.persistence.adapter;

import com.example.PruebaSubocol.domain.model.Order;
import com.example.PruebaSubocol.infrastructure.adapter.persistence.entity.OrderEntity;
import org.springframework.stereotype.Component;

@Component
public class OrderMapper {

    public OrderEntity toEntity(Order order) {
        return OrderEntity.builder()
                .id(order.getId())
                .productName(order.getProductName())
                .quantity(order.getQuantity())
                .totalAmount(order.getTotalAmount())
                .status(OrderEntity.OrderStatus.valueOf(order.getStatus().name()))
                .userId(order.getUserId())
                .createdAt(order.getCreatedAt())
                .updatedAt(order.getUpdatedAt())
                .build();
    }

    public Order toDomain(OrderEntity entity) {
        return Order.builder()
                .id(entity.getId())
                .productName(entity.getProductName())
                .quantity(entity.getQuantity())
                .totalAmount(entity.getTotalAmount())
                .status(Order.OrderStatus.valueOf(entity.getStatus().name()))
                .userId(entity.getUserId())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

}
