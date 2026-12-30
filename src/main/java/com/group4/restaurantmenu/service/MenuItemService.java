package com.group4.restaurantmenu.service;

import com.group4.restaurantmenu.dto.MenuItemRequestDto;
import com.group4.restaurantmenu.dto.MenuItemResponseDto;
import com.group4.restaurantmenu.entity.Category;
import com.group4.restaurantmenu.entity.MenuItem;
import com.group4.restaurantmenu.repository.CategoryRepository;
import com.group4.restaurantmenu.repository.MenuItemRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MenuItemService {

    private final MenuItemRepository menuItemRepository;
    private final CategoryRepository categoryRepository;

    public MenuItemService(
            MenuItemRepository menuItemRepository,
            CategoryRepository categoryRepository) {
        this.menuItemRepository = menuItemRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<MenuItemResponseDto> getAllMenuItems() {
        return menuItemRepository.findAll()
                .stream()
                .map(this::convertToResponseDto)
                .toList();
    }

    public MenuItemResponseDto getMenuItemById(Long id) {
        MenuItem item = menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Menu item not found: " + id));

        return convertToResponseDto(item);
    }

    public List<MenuItemResponseDto> getMenuItemsByCategoryId(Long categoryId) {
        return menuItemRepository.findAll()
                .stream()
                .filter(item -> item.getCategory().getId().equals(categoryId))
                .map(this::convertToResponseDto)
                .toList();
    }

    public MenuItemResponseDto createMenuItem(MenuItemRequestDto requestDto) {
        Category category = categoryRepository.findById(requestDto.getCategoryId())
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));

        MenuItem item = new MenuItem();
        item.setName(requestDto.getName());
        item.setDescription(requestDto.getDescription());
        item.setPrice(requestDto.getPrice());
        item.setAvailable(requestDto.getAvailable() != null
                ? requestDto.getAvailable() : true);
        item.setCategory(category);

        MenuItem savedItem = menuItemRepository.save(item);

        return convertToResponseDto(savedItem);
    }

    public MenuItemResponseDto updateMenuItem(
            Long id, MenuItemRequestDto requestDto) {

        MenuItem item = menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Menu item not found: " + id));

        Category category = categoryRepository.findById(requestDto.getCategoryId())
                .orElseThrow(() ->
                        new RuntimeException("Category not found"));

        item.setName(requestDto.getName());
        item.setDescription(requestDto.getDescription());
        item.setPrice(requestDto.getPrice());
        item.setAvailable(requestDto.getAvailable() != null
                ? requestDto.getAvailable() : true);
        item.setCategory(category);

        MenuItem updatedItem = menuItemRepository.save(item);

        return convertToResponseDto(updatedItem);
    }

    public void deleteMenuItem(Long id) {
        MenuItem item = menuItemRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Menu item not found: " + id));

        menuItemRepository.delete(item);
    }

    private MenuItemResponseDto convertToResponseDto(MenuItem item) {
        MenuItemResponseDto responseDto = new MenuItemResponseDto();

        responseDto.setId(item.getId());
        responseDto.setName(item.getName());
        responseDto.setDescription(item.getDescription());
        responseDto.setPrice(item.getPrice());
        responseDto.setAvailable(item.getAvailable());
        responseDto.setCategoryId(item.getCategory().getId());

        return responseDto;
    }
}