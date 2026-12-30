package com.group4.restaurantmenuapi.service;

import com.group4.restaurantmenuapi.dto.MenuItemRequestDto;
import com.group4.restaurantmenuapi.dto.MenuItemResponseDto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MenuItemService {

    private final List<MenuItemResponseDto> items = new ArrayList<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<MenuItemResponseDto> getAllMenuItems() {
        return new ArrayList<>(items);
    }

    public MenuItemResponseDto getMenuItemById(Long id) {
        return items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Menu item not found: " + id));
    }

    public List<MenuItemResponseDto> getMenuItemsByCategoryId(Long categoryId) {
        return items.stream()
                .filter(i -> categoryId.equals(i.getCategoryId()))
                .toList();
    }

    public MenuItemResponseDto createMenuItem(MenuItemRequestDto req) {
        MenuItemResponseDto dto = new MenuItemResponseDto();
        dto.setId(nextId.getAndIncrement());
        dto.setName(req.getName());
        dto.setDescription(req.getDescription());
        dto.setPrice(req.getPrice());
        dto.setAvailable(req.getAvailable());
        dto.setCategoryId(req.getCategoryId());
        items.add(dto);
        return dto;
    }

    public MenuItemResponseDto updateMenuItem(Long id, MenuItemRequestDto req) {
        MenuItemResponseDto existing = getMenuItemById(id);
        existing.setName(req.getName());
        existing.setDescription(req.getDescription());
        existing.setPrice(req.getPrice());
        existing.setAvailable(req.getAvailable());
        existing.setCategoryId(req.getCategoryId());
        return existing;
    }

    public void deleteMenuItem(Long id) {
        items.removeIf(i -> i.getId().equals(id));
    }
}