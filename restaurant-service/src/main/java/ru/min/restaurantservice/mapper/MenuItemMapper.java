package ru.min.restaurantservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;
import ru.min.restaurantservice.dto.request.MenuItemRequest;
import ru.min.restaurantservice.dto.response.MenuItemResponse;
import ru.min.restaurantservice.entity.MenuItem;
import ru.min.restaurantservice.entity.Restaurant;

import java.util.List;

@Component public interface MenuItemMapper {

    default MenuItem toEntity(MenuItemRequest request, Restaurant restaurant) {
        if (request == null) {
            return null;
        }
        MenuItem menuItem = new MenuItem();
        menuItem.setName(request.getName());
        menuItem.setPrice(request.getPrice());
        menuItem.setRestaurant(restaurant);
        return menuItem;
    }

    @Mapping(target = "restaurantId", source = "restaurant.id")
    MenuItemResponse toResponse(MenuItem menuItem);

    List<MenuItemResponse> toResponseList(List<MenuItem> items);
}
