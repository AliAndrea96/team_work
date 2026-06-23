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
    @Column(name = "titolo_trasferta", nullable = false) // 💾 Allineato al database Postgres
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "stato") // 💾 Allineato al database Postgres
    private ReportStatus status;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "data_creazione") // 💾 Allineato al database Postgres
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "expenseReport", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExpenseItem> items;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.status = ReportStatus.PENDING;
    }
}