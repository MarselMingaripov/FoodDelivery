package ru.min.orderservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.min.orderservice.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}

