package ru.min.restaurantservice.mapper;

import org.mapstruct.Mapper;
import org.springframework.stereotype.Component;
import ru.min.restaurantservice.dto.request.RestaurantRequest;
import ru.min.restaurantservice.dto.response.RestaurantResponse;
import ru.min.restaurantservice.entity.Restaurant;

import java.util.List;

@Component
public interface RestaurantMapper {
    Restaurant toEntity(RestaurantRequest request);

    RestaurantResponse toResponse(Restaurant restaurant);

    List<RestaurantResponse> toResponseList(List<Restaurant> restaurants);
}
