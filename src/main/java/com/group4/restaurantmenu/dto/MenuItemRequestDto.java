package com.group4.restaurantmenuapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MenuItemRequestDto {
    @NotBlank(message = "Name is required")
    private String name;

    @Size(max = 255)
    private String description;

    @Positive(message = "Price must be greater than 0")
    private Double price;

    private Boolean available;
    private Long categoryId;
}
