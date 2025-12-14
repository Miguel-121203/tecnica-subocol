package com.example.PruebaSubocol.infrastructure.adapter.persistence;

import com.example.PruebaSubocol.domain.model.Order;
import com.example.PruebaSubocol.domain.repository.OrderRepository;
import com.example.PruebaSubocol.infrastructure.adapter.persistence.adapter.OrderJpaRepository;
import com.example.PruebaSubocol.infrastructure.adapter.persistence.adapter.OrderMapper;
import com.example.PruebaSubocol.infrastructure.adapter.persistence.entity.OrderEntity;
import com.example.PruebaSubocol.infrastructure.exception.ApiException;
import com.example.PruebaSubocol.infrastructure.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class OrderRepositoryAdapter implements OrderRepository {
    private final OrderJpaRepository jpaRepository;
    private final OrderMapper mapper;

            @Override
    public Order save(Order order) {
                OrderEntity entity = mapper.toEntity(order);
                OrderEntity savedEntity = jpaRepository.save(entity);
                return mapper.toDomain(savedEntity);
            }

    @Override
    public Optional<Order> findById(Long id) {
        if (id == null || id <= 0) {
            throw new ApiException(ErrorCode.INVALID_ORDER_AMOUNT,
                    "Invalid order ID");
        }
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
}
