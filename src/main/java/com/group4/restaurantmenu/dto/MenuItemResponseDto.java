package com.group4.restaurantmenuapi.dto;

import lombok.Data;

@Data
public class MenuItemResponseDto {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Boolean available;
    private Long categoryId;
}