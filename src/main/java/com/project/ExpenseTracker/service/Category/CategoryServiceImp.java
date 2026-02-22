package com.project.ExpenseTracker.service.Category;

import com.project.ExpenseTracker.dto.CategoryDtos.CategoryRequestDto;
import com.project.ExpenseTracker.dto.CategoryDtos.CategoryResponseDto;
import com.project.ExpenseTracker.entity.Category;
import com.project.ExpenseTracker.exception.AlreadyExistException;
import com.project.ExpenseTracker.exception.NotFoundException;
import com.project.ExpenseTracker.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class CategoryServiceImp implements CategoryService {
    private final CategoryRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto request){
        if(repository.existsByName(request.getName())){
            throw new AlreadyExistException("This Category type already exists.");
        }
        Category category=modelMapper.map(request, Category.class);
        repository.save(category);

        return modelMapper.map(category, CategoryResponseDto.class);
    }

    @Override
    public CategoryResponseDto findCategoryById(Long id){
        Category category=repository.findById(id).orElseThrow(
                ()->new NotFoundException("Category not found"));

        return modelMapper.map(category, CategoryResponseDto.class);
    }

    @Override
    public List<CategoryResponseDto> getAllCategories(){
        return repository.findAll().stream()
                .map(category->modelMapper.map(category, CategoryResponseDto.class)).toList();
    }

    private Category findEntity(Long id){
        return repository.findById(id).orElseThrow(
                ()->new NotFoundException("Invalid Category id"));

    }

    @Override
    public void deleteCategory(Long id){
        Category category=findEntity(id);
        repository.delete(category);
    }

    @Override
    public CategoryResponseDto updateCategory(CategoryRequestDto request, Long id){
        Category category=findEntity(id);
        if (!category.getName().equals(request.getName())
                && repository.existsByName(request.getName())) {
            throw new AlreadyExistException("The category Name already exists");
        }
        category.setName(request.getName());
        repository.save(category);

        return modelMapper.map(category, CategoryResponseDto.class);
    }





}
