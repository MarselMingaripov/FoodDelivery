package ru.min.restaurantservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.min.restaurantservice.dto.request.RestaurantRequest;
import ru.min.restaurantservice.dto.response.RestaurantResponse;
import ru.min.restaurantservice.entity.Restaurant;
import ru.min.restaurantservice.exception.ResourceNotFoundException;
import ru.min.restaurantservice.mapper.RestaurantMapper;
import ru.min.restaurantservice.repository.RestaurantRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;
    private final RestaurantMapper mapper;

    public RestaurantResponse create(RestaurantRequest request) {
        Restaurant restaurant = mapper.toEntity(request);
        return mapper.toResponse(restaurantRepository.save(restaurant));
    }

    public List<RestaurantResponse> getAll() {
        return restaurantRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public Restaurant getEntityById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant not found"));
    }
}


