package ru.min.orderservice.dto.request;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderRequest {
    private Long userId;
    private Long restaurantId;
    private List<Long> menuItemIds; // список id блюд
}


