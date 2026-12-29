
package com.group4.restaurantmenu.controller;

// Name: Ebrima Saho
// Matric Number: 22513103
// Role: Category Controller

import com.group4.restaurantmenu.dto.CategoryRequestDto;
import com.group4.restaurantmenu.dto.CategoryResponseDto;
import com.group4.restaurantmenu.service.CategoryService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // Get all categories
    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> getAllCategories() {
        List<CategoryResponseDto> categories =
                categoryService.getAllCategories();

        return ResponseEntity.ok(categories);
    }

    // Get category by ID
    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> getCategoryById(
            @PathVariable Long id) {

        CategoryResponseDto category =
                categoryService.getCategoryById(id);

        return ResponseEntity.ok(category);
    }

    // Create a new category
    @PostMapping
    public ResponseEntity<CategoryResponseDto> createCategory(
            @Valid @RequestBody CategoryRequestDto requestDto) {

        CategoryResponseDto createdCategory =
                categoryService.createCategory(requestDto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(createdCategory);
    }

    // Update an existing category
    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody CategoryRequestDto requestDto) {

        CategoryResponseDto updatedCategory =
                categoryService.updateCategory(id, requestDto);

        return ResponseEntity.ok(updatedCategory);
    }

    // Delete a category
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(
            @PathVariable Long id) {

        categoryService.deleteCategory(id);

        return ResponseEntity.noContent().build();
    }
}
