package ru.min.restaurantservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.min.restaurantservice.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {}
