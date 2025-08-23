package ru.min.orderservice.mapper;

import org.mapstruct.Mapper;
import ru.min.orderservice.dto.request.OrderRequest;
import ru.min.orderservice.dto.response.OrderResponse;
import ru.min.orderservice.entity.Order;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    Order toEntity(OrderRequest request);

    // Ответ пользователю
    OrderResponse toResponse(Order order);
}



