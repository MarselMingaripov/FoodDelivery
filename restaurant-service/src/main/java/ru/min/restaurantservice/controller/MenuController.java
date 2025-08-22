package ru.min.restaurantservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.min.restaurantservice.dto.request.MenuItemRequest;
import ru.min.restaurantservice.dto.response.MenuItemResponse;
import ru.min.restaurantservice.entity.MenuItem;
import ru.min.restaurantservice.service.MenuItemService;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
@RequiredArgsConstructor
public class MenuController {
    private final MenuItemService menuItemService;

    @PostMapping("/{restaurantId}")
    public ResponseEntity<MenuItemResponse> addMenuItem(
            @PathVariable Long restaurantId,
            @RequestBody MenuItemRequest request
    ) {
        return ResponseEntity.ok(menuItemService.addMenuItem(restaurantId, request));
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity<List<MenuItemResponse>> getMenu(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(menuItemService.getMenu(restaurantId));
    }
}


