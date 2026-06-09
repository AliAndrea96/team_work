package com.example.team_work.entity;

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

    @NotBlank(message = "Il titolo della trasferta non può essere vuoto")
    private String titoloTrasferta;

    @Enumerated(EnumType.STRING)
    private ReportStatus stato;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private LocalDateTime dataCreazione;

    // Relazione speculare a cascata per vedere le voci dal report
    @OneToMany(mappedBy = "expenseReport", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExpenseItem> items;

    @PrePersist
    protected void onCreate() {
        this.dataCreazione = LocalDateTime.now();
        this.stato = ReportStatus.PENDING;
    }
}