package com.project.ExpenseTracker.repository;

import com.project.ExpenseTracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    List<Expense> findByUser_Id(Long id);
    List<Expense> findByCategory_Id(Long id);
    List<Expense>findByExpenseDateBetween(LocalDate startDate, LocalDate endDate);

    @Query("""
            SELECT SUM(e.amount)
            FROM Expense e
            WHERE e.user.id= :userId
            AND MONTH(e.expenseDate)= :month
            AND YEAR(e.expenseDate)= :year
            """)
    Double getMonthlyTotal(Long userId, int month, int year);
}
