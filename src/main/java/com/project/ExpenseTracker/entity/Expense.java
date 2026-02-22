package com.project.ExpenseTracker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@Getter
@Setter

@Entity
@Table(name="expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="expense_id")
    private Long id;

    @Column(name="amount")
    @NotNull
    private Double amount;

    @Column(name="expense_description")
    private String description;

    @Column(name = "expense_date")
    private LocalDate expenseDate;

    @Column(name="created_at")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private  User user;

    @ManyToOne
    @JoinColumn(name="category_id", nullable = false)
    private  Category category;
}
