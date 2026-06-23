package com.example.team_work.expense.entity;

import com.example.team_work.auth.entity.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "expense_reports")
@Data
public class ExpenseReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "The report title cannot be empty")
    private String title; // Tradotto da titoloTrasferta

    @Enumerated(EnumType.STRING)
    private ReportStatus status; // Tradotto da stato

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDateTime createdAt; // Tradotto da dataCreazione

    @OneToMany(mappedBy = "expenseReport", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExpenseItem> items;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = ReportStatus.PENDING;
    }
}