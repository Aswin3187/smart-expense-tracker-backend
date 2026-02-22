package com.project.ExpenseTracker.controller;

import com.project.ExpenseTracker.dto.ExpenseDtos.ExpenseRequestDto;
import com.project.ExpenseTracker.dto.ExpenseDtos.ExpenseResponseDto;
import com.project.ExpenseTracker.service.Expense.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("${api.prefix}/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    // Create Expense
    @PostMapping
    public ResponseEntity<ExpenseResponseDto> createExpense(
            @RequestBody ExpenseRequestDto request) {

        return new ResponseEntity<>(
                expenseService.createExpense(request),
                HttpStatus.CREATED
        );
    }

    // Get Expense By ID
    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDto> getExpenseById(
            @PathVariable Long id) {

        return ResponseEntity.ok(expenseService.getExpenseById(id));
    }

    // Get Expenses By User
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ExpenseResponseDto>> getExpensesByUser(
            @PathVariable Long userId) {

        return ResponseEntity.ok(
                expenseService.getExpensesByUser(userId)
        );
    }

    // Get Expenses By Category
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<ExpenseResponseDto>> getExpensesByCategory(
            @PathVariable Long categoryId) {

        return ResponseEntity.ok(
                expenseService.getExpensesByCategory(categoryId)
        );
    }

    // Get Expenses Between Dates
    @GetMapping("/dates")
    public ResponseEntity<List<ExpenseResponseDto>> getExpensesBetweenDates(
            @RequestParam LocalDate start,
            @RequestParam LocalDate end) {

        return ResponseEntity.ok(
                expenseService.getExpensesBetweenDates(start, end)
        );
    }

    // Update Expense
    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDto> updateExpense(
            @RequestBody ExpenseRequestDto request,
            @PathVariable Long id) {

        return ResponseEntity.ok(
                expenseService.updateExpense(request, id)
        );
    }

    // Delete Expense
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpenseById(id);
        return ResponseEntity.noContent().build();
    }

    // Get Monthly Total
    @GetMapping("/monthly")
    public ResponseEntity<Double> getMonthlyTotal(
            @RequestParam Long userId,
            @RequestParam int month,
            @RequestParam int year) {

        return ResponseEntity.ok(
                expenseService.getMonthly(userId, month, year)
        );
    }
}