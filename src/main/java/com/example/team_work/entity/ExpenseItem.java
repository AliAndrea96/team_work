package com.example.team_work.entity;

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

    @NotNull(message = "La categoria è obbligatoria")
    @Enumerated(EnumType.STRING)
    private ItemCategory categoria;

    @NotNull(message = "L'importo è obbligatorio")
    @Min(value = 0, message = "L'importo non può essere negativo")
    private Double importo;

    @ManyToOne
    @JoinColumn(name = "expense_report_id")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private ExpenseReport expenseReport;
}