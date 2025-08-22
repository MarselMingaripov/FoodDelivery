package ru.min.restaurantservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.min.restaurantservice.dto.request.MenuItemRequest;
import ru.min.restaurantservice.dto.response.MenuItemResponse;
import ru.min.restaurantservice.entity.MenuItem;
import ru.min.restaurantservice.entity.Restaurant;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MenuItemMapper {

    // Ручной default метод для привязки ресторана
    default MenuItem toEntity(MenuItemRequest request, Restaurant restaurant) {
        if (request == null) return null;
        MenuItem menuItem = new MenuItem();
        menuItem.setName(request.getName());
        menuItem.setPrice(request.getPrice());
        menuItem.setRestaurant(restaurant);
        return menuItem;
    }

    // Преобразуем MenuItem -> MenuItemResponse
    default MenuItemResponse toResponse(MenuItem menuItem) {
        if (menuItem == null) return null;
        return MenuItemResponse.builder()
                .id(menuItem.getId())
                .name(menuItem.getName())
                .price(menuItem.getPrice())
                .restaurantId(menuItem.getRestaurant().getId()) // здесь безопасно, геттер есть
                .build();
    }

    default List<MenuItemResponse> toResponseList(List<MenuItem> items) {
        return items.stream().map(this::toResponse).toList();
    }
}
