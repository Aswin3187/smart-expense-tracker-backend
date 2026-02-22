package com.project.ExpenseTracker.service.Expense;

import com.project.ExpenseTracker.dto.ExpenseDtos.ExpenseRequestDto;
import com.project.ExpenseTracker.dto.ExpenseDtos.ExpenseResponseDto;
import com.project.ExpenseTracker.entity.Expense;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseService {
    ExpenseResponseDto createExpense(ExpenseRequestDto request);
    List<ExpenseResponseDto> getExpensesByUser(Long userId);
    ExpenseResponseDto getExpenseById(Long Id);
    List<ExpenseResponseDto> getExpensesByCategory(Long categoryId);
    List<ExpenseResponseDto>getExpensesBetweenDates(LocalDate start, LocalDate end);
    Double getMonthly(Long userId, int month, int year);
    void deleteExpenseById(Long id);
    ExpenseResponseDto updateExpense(ExpenseRequestDto request, Long id);

}
