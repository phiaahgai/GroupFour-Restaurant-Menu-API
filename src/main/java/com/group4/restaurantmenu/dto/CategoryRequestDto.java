package com.group4.restaurantmenu.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryRequestDto {

    @NotBlank(message = "Category name is required")
    private String name;

    @Size(max = 255, message = "Description cannot exceed 255 characters")
    private String description;
}