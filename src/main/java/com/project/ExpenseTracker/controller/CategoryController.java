package com.project.ExpenseTracker.controller;

import com.project.ExpenseTracker.dto.CategoryDtos.CategoryRequestDto;
import com.project.ExpenseTracker.dto.CategoryDtos.CategoryResponseDto;
import com.project.ExpenseTracker.service.Category.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/categories")
public class CategoryController {

    private final CategoryService categoryService;


    @PostMapping
    public ResponseEntity<CategoryResponseDto> createCategory(
            @RequestBody CategoryRequestDto request) {

        return new ResponseEntity<>(
                categoryService.createCategory(request),
                HttpStatus.CREATED
        );
    }


    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> getAllCategories() {
        return ResponseEntity.ok(categoryService.getAllCategories());
    }


    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> getCategoryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(categoryService.findCategoryById(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> updateCategory(
            @RequestBody CategoryRequestDto request,
            @PathVariable Long id) {

        return ResponseEntity.ok(
                categoryService.updateCategory(request, id)
        );
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}