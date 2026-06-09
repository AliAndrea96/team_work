package com.example.team_work.service;

import com.example.team_work.entity.ExpenseItem;
import com.example.team_work.entity.ExpenseReport;
import com.example.team_work.entity.ReportStatus;
import com.example.team_work.entity.User;
import com.example.team_work.repository.ExpenseItemRepository;
import com.example.team_work.repository.ExpenseReportRepository;
import com.example.team_work.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseReportService {

    private final ExpenseReportRepository expenseReportRepository;
    private final ExpenseItemRepository expenseItemRepository;
    private final UserRepository userRepository;

    // 🛡️ Verifica se l'utente è il proprietario della nota spese
    public boolean isOwner(Long reportId, String username) {
        return expenseReportRepository.findById(reportId)
                .map(report -> report.getUser().getUsername().equals(username))
                .orElse(false);
    }

    // 🔍 Seleziona i report PENDING sopra la soglia monetaria
    public List<ExpenseReport> getHighAmountPendingReports(Double soglia) {
        return expenseReportRepository.findPendingReportsExceedingAmount(soglia);
    }

    // 🍕 Aggiunge una voce di costo controllando la proprietà
    public ExpenseItem addItemToReport(Long reportId, ExpenseItem item, String username) {
        if (!isOwner(reportId, username)) {
            throw new SecurityException("Non sei il proprietario di questa nota spese!");
        }

        ExpenseReport report = expenseReportRepository.findById(reportId)
                .orElseThrow(() -> new IllegalArgumentException("Nota spese non trovata"));

        item.setExpenseReport(report);
        return expenseItemRepository.save(item);
    }

    // 👑 Cambia lo stato della nota spese (solo per i manager)
    public void updateReportStatus(Long reportId, ReportStatus nuovoStato) {
        ExpenseReport report = expenseReportRepository.findById(reportId)
                .orElseThrow(() -> new IllegalArgumentException("Nota spese non trovato"));

        report.setStato(nuovoStato);
        expenseReportRepository.save(report);
    }

    // 📄 Crea un nuovo report legandolo all'utente corrente
    public ExpenseReport createReport(ExpenseReport report, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Utente non trovato"));

        report.setUser(user);
        return expenseReportRepository.save(report);
    }
}