package com.example.PruebaSubocol.infrastructure.adapter.persistence.adapter;

import com.example.PruebaSubocol.infrastructure.adapter.persistence.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderJpaRepository extends JpaRepository<OrderEntity, Long> {
}
