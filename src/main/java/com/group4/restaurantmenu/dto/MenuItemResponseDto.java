package com.group4.restaurantmenu.dto;

import lombok.Data;

import java.math.BigDecimal;

import java.math.BigDecimal;

@Data
public class MenuItemResponseDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Boolean available;
    private Long categoryId;
}