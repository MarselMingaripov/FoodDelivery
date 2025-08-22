package ru.min.restaurantservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.min.restaurantservice.entity.MenuItem;

import java.util.List;


public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByRestaurantId(Long restaurantId);
}
