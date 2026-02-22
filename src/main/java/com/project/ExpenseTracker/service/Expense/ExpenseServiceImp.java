package com.project.ExpenseTracker.service.Expense;

import com.project.ExpenseTracker.dto.ExpenseDtos.ExpenseRequestDto;
import com.project.ExpenseTracker.dto.ExpenseDtos.ExpenseResponseDto;
import com.project.ExpenseTracker.entity.Category;
import com.project.ExpenseTracker.entity.Expense;
import com.project.ExpenseTracker.entity.User;
import com.project.ExpenseTracker.exception.NotFoundException;
import com.project.ExpenseTracker.repository.CategoryRepository;
import com.project.ExpenseTracker.repository.ExpenseRepository;
import com.project.ExpenseTracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ExpenseServiceImp implements ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    private final ModelMapper modelMapper;

    @Override
    public ExpenseResponseDto createExpense(ExpenseRequestDto request){
        User user=findUser(request.getUserId());

        Category category=findCategory(request.getCategoryId());
        Expense expense = new Expense();
        expense.setAmount(request.getAmount());
        expense.setDescription(request.getDescription());
        expense.setExpenseDate(request.getExpenseDate());
        expense.setUser(user);
        expense.setCategory(category);
        expense.setCreatedAt(LocalDateTime.now());
        Expense saved=expenseRepository.save(expense);
        ExpenseResponseDto response =
                modelMapper.map(saved, ExpenseResponseDto.class);

        response.setUserId(saved.getUser().getId());
        response.setCategoryId(saved.getCategory().getId());

        return response;


    }


    @Override
    public List<ExpenseResponseDto> getExpensesByUser(Long userId){
        User user=findUser(userId);
        return expenseRepository.findByUser_Id(userId).stream()
                .map( expense ->{
                    ExpenseResponseDto dto=modelMapper.map(expense,ExpenseResponseDto.class);
                    dto.setUserId(expense.getUser().getId());
                    dto.setCategoryId(expense.getCategory().getId());
                    return dto;
                }).toList();

    }
    @Override
    public ExpenseResponseDto getExpenseById(Long id){
        Expense expense=findExpense(id);
        ExpenseResponseDto dto = modelMapper.map(expense, ExpenseResponseDto.class);
        dto.setUserId(expense.getUser().getId());
        dto.setCategoryId(expense.getCategory().getId());
        return dto;
    }

    @Override
    public void deleteExpenseById(Long id){
        Expense expense=findExpense(id);
        expenseRepository.delete(expense);
    }

    @Override
    public ExpenseResponseDto updateExpense(ExpenseRequestDto request, Long id){
        Expense expense=findExpense(id);

        expense.setAmount(request.getAmount());
        expense.setDescription(request.getDescription());
        expense.setExpenseDate(request.getExpenseDate());

        Expense updated=expenseRepository.save(expense);
        ExpenseResponseDto dto=modelMapper.map(updated, ExpenseResponseDto.class);
        dto.setUserId(updated.getUser().getId());
        dto.setCategoryId(updated.getCategory().getId());

        return dto;

    }

    @Override
    public List<ExpenseResponseDto> getExpensesByCategory(Long categoryId){
        findCategory(categoryId);

        return expenseRepository.findByCategory_Id(categoryId)
                .stream().map((expense ->{
                    ExpenseResponseDto dto=modelMapper.map(expense,ExpenseResponseDto.class);
                    dto.setUserId(expense.getUser().getId());
                    dto.setCategoryId(expense.getCategory().getId());
                    return dto;} )).toList();
    }

    @Override
    public List<ExpenseResponseDto>getExpensesBetweenDates(LocalDate start, LocalDate end){
        return expenseRepository.findByExpenseDateBetween(start, end)
                .stream().map(expense -> {
                    ExpenseResponseDto dto=modelMapper.map(expense, ExpenseResponseDto.class);
                    dto.setUserId(expense.getUser().getId());
                    dto.setCategoryId(expense.getCategory().getId());
                    return dto;
                }).toList();
    }

    @Override
    public Double getMonthly(Long userId, int month, int year){
        findUser(userId);
        Double total=expenseRepository.getMonthlyTotal(userId,month,year);

        return total!=null? total:0.0;
    }

    private User findUser(Long id){
        return userRepository.findById(id).orElseThrow(
                ()->new NotFoundException("There is no Customer in this ID"));

    }

    private Category findCategory(Long id){
        return categoryRepository.findById(id).orElseThrow(
                ()->new NotFoundException("There is no Category in this ID"));
    }

    private Expense findExpense(Long id){
        return expenseRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Expense not found in this id"));
    }

}
