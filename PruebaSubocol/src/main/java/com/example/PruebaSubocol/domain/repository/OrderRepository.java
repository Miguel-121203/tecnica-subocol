package com.example.PruebaSubocol.domain.repository;

import com.example.PruebaSubocol.domain.model.Order;

import java.util.Optional;

public interface OrderRepository {

    Order save(Order order);
    Optional<Order> findById(Long id);
}
