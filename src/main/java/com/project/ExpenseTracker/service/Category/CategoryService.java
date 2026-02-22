package com.project.ExpenseTracker.service.Category;

import com.project.ExpenseTracker.dto.CategoryDtos.CategoryRequestDto;
import com.project.ExpenseTracker.dto.CategoryDtos.CategoryResponseDto;

import java.util.List;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto request);

    List<CategoryResponseDto> getAllCategories();

    CategoryResponseDto findCategoryById(Long id);

    void deleteCategory(Long id);

    CategoryResponseDto updateCategory(CategoryRequestDto request, Long id);
}
