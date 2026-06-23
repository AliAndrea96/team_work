package com.example.team_work.expense.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "expense_items")
@Data
public class ExpenseItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Category is required")
    @Enumerated(EnumType.STRING)
    private ItemCategory category; // Tradotto da categoria

    @NotNull(message = "Amount is required")
    @Min(value = 0, message = "Amount cannot be negative")
    private Double amount; // Tradotto da importo

    @ManyToOne
    @JoinColumn(name = "expense_report_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private ExpenseReport expenseReport;
}