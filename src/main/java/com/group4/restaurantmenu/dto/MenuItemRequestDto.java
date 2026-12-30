package com.group4.restaurantmenu.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class MenuItemRequestDto {
    @NotBlank(message = "Name is required")
    private String name;

    @Size(max = 255)
    private String description;

    @Positive(message = "Price must be greater than 0")
    private BigDecimal price;

    private Boolean available;
    private Long categoryId;
}
