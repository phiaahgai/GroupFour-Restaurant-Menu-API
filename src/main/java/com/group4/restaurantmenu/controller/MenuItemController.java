// Name: Fatoumata Keita
// Mat No: 22616061
// Role: MenuItem Controller

package com.group4.restaurantmenuapi.controller;

import com.group4.restaurantmenuapi.dto.MenuItemRequestDto;
import com.group4.restaurantmenuapi.dto.MenuItemResponseDto;
import com.group4.restaurantmenuapi.service.MenuItemService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@RequiredArgsConstructor
public class MenuItemController {

    private final MenuItemService menuItemService;

    // 1. Get all menu items
    @GetMapping
    public ResponseEntity<List<MenuItemResponseDto>> getAllMenuItems() {

        return ResponseEntity.ok(
                menuItemService.getAllMenuItems()
        );
    }

    // 2. Get a menu item by ID
    @GetMapping("/{id}")
    public ResponseEntity<MenuItemResponseDto> getMenuItemById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                menuItemService.getMenuItemById(id)
        );
    }

    // 3. Create a new menu item
    @PostMapping
    public ResponseEntity<MenuItemResponseDto> createMenuItem(
            @Valid @RequestBody MenuItemRequestDto requestDto) {

        MenuItemResponseDto savedMenuItem =
                menuItemService.createMenuItem(requestDto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedMenuItem);
    }

    // 4. Update a menu item
    @PutMapping("/{id}")
    public ResponseEntity<MenuItemResponseDto> updateMenuItem(
            @PathVariable Long id,
            @Valid @RequestBody MenuItemRequestDto requestDto) {

        MenuItemResponseDto updatedMenuItem =
                menuItemService.updateMenuItem(id, requestDto);

        return ResponseEntity.ok(updatedMenuItem);
    }

    // 5. Delete a menu item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(
            @PathVariable Long id) {

        menuItemService.deleteMenuItem(id);

        return ResponseEntity.noContent().build();
    }
}