package com.project.ExpenseTracker.dto.ExpenseDtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ExpenseResponseDto {

    private Long id;
    private Double amount;
    private String description;
    private LocalDate expenseDate;
    private Long userId;
    private Long categoryId;
}
