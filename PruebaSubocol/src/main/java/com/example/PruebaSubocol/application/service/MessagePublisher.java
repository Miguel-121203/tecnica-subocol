package com.example.PruebaSubocol.application.service;

import com.example.PruebaSubocol.domain.model.Order;

public interface MessagePublisher {
    void publishOrderCreated(Order order);
}
