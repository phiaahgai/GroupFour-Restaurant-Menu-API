/*
 * Name: Victor Gideon Omotowa
 * Matriculation Number: 22616100
 * Role: Category Service
 */
package com.group4.restaurantmenu.service;

import com.group4.restaurantmenu.dto.CategoryRequestDto;
import com.group4.restaurantmenu.dto.CategoryResponseDto;
import com.group4.restaurantmenu.entity.Category;
import com.group4.restaurantmenu.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    public CategoryResponseDto getCategoryById(Long id) {
        return toDto(findCategory(id));
    }

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto requestDto) {
        String name = requestDto.getName().trim();
        checkNameIsFree(name);

        Category category = new Category();
        category.setName(name);
        category.setDescription(requestDto.getDescription());
        return toDto(categoryRepository.save(category));
    }

    @Override
    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto requestDto) {
        Category category = findCategory(id);
        String name = requestDto.getName().trim();

        // Only check for duplicates if the name is actually changing
        if (!category.getName().equalsIgnoreCase(name)) {
            checkNameIsFree(name);
        }

        category.setName(name);
        category.setDescription(requestDto.getDescription());
        return toDto(categoryRepository.save(category));
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.delete(findCategory(id));
    }

    // Finds a category or returns 404
    private Category findCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found with id " + id));
    }

    // Returns 409 if the name is already used
    private void checkNameIsFree(String name) {
        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Category name already exists: " + name);
        }
    }

    // Converts the database object into the response object
    private CategoryResponseDto toDto(Category category) {
        CategoryResponseDto dto = new CategoryResponseDto();
        dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        return dto;
    }
}
