package ru.min.orderservice.service;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.min.orderservice.dto.request.OrderRequest;
import ru.min.orderservice.dto.response.OrderResponse;
import ru.min.orderservice.entity.Order;
import ru.min.orderservice.entity.OrderItem;
import ru.min.orderservice.mapper.OrderMapper;
import ru.min.orderservice.repository.OrderRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    // тут можно будет подключить Feign-клиент для restaurant-service,
    // чтобы вытягивать цены и названия блюд по их id
    // private final RestaurantClient restaurantClient;

    @Transactional
    public OrderResponse createOrder(OrderRequest request) {
        // создаём заказ
        Order order = orderMapper.toEntity(request);

        // формируем позиции заказа
        List<OrderItem> items = request.getMenuItemIds().stream()
                .map(menuItemId -> OrderItem.builder()
                        .menuItemId(menuItemId)
                        .quantity(1) // пока фиксировано = 1
                        .order(order)
                        .build()
                ).toList();

        order.setItems(items);

        // сохраняем заказ
        Order saved = orderRepository.save(order);

        return orderMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId).stream()
                .map(orderMapper::toResponse)
                .toList();
    }
}


