package ru.min.orderservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.min.orderservice.entity.Order;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);
}

