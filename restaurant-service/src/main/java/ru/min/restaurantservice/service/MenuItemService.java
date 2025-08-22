package ru.min.restaurantservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.min.restaurantservice.dto.request.MenuItemRequest;
import ru.min.restaurantservice.dto.response.MenuItemResponse;
import ru.min.restaurantservice.entity.MenuItem;
import ru.min.restaurantservice.entity.Restaurant;
import ru.min.restaurantservice.mapper.MenuItemMapper;
import ru.min.restaurantservice.repository.MenuItemRepository;
import ru.min.restaurantservice.repository.RestaurantRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {
    private final MenuItemRepository menuItemRepository;
    private final RestaurantService restaurantService;
    private final MenuItemMapper mapper;

    public MenuItemResponse addMenuItem(Long restaurantId, MenuItemRequest request) {
        Restaurant restaurant = restaurantService.getEntityById(restaurantId);
        MenuItem menuItem = mapper.toEntity(request, restaurant);
        return mapper.toResponse(menuItemRepository.save(menuItem));
    }

    public List<MenuItemResponse> getMenu(Long restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}


