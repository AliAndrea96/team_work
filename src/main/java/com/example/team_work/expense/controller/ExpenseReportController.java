package com.example.team_work.expense.controller;

import com.example.team_work.expense.dto.ExpenseReportDto;
import com.example.team_work.expense.dto.ExpenseItemDto;
import com.example.team_work.expense.entity.ExpenseItem;
import com.example.team_work.expense.entity.ExpenseReport;
import com.example.team_work.expense.entity.ReportStatus;
import com.example.team_work.expense.service.ExpenseReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ExpenseReportController {

    private final ExpenseReportService expenseReportService;

    // 📤 Crea un nuovo Report di Trasferta
    @PostMapping
    public ResponseEntity<ExpenseReport> createReport(
            @Valid @RequestBody ExpenseReportDto reportDto,
            Principal principal) {

        ExpenseReport report = new ExpenseReport();
        report.setTitle(reportDto.getTitoloTrasferta());

        ExpenseReport savedReport = expenseReportService.createReport(report, principal.getName());
        return ResponseEntity.ok(savedReport);
    }

    // ➕ Aggiunge un Elemento di Costo alla Trasferta (AddExpenseItem)
    @PostMapping("/{reportId}/items")
    @PreAuthorize("@expenseService.isOwner(#reportId, principal.username)") // 🟢 Ripristinato: corretto per il tipo User di Spring Security
    public ResponseEntity<ExpenseItem> addItemToReport(
            @PathVariable Long reportId,
            @Valid @RequestBody ExpenseItemDto itemDto,
            Principal principal) {

        // Conversione esplicita dal DTO all'Entity JPA con campi inglesi
        ExpenseItem item = new ExpenseItem();
        item.setCategory(itemDto.getCategoria());
        item.setAmount(itemDto.getImporto());

        ExpenseItem savedItem = expenseReportService.addItemToReport(reportId, item, principal.getName());
        return ResponseEntity.ok(savedItem);
    }

    // 🔄 Modifica lo Stato del Report (Solo ROLE_MANAGER)
    @PutMapping("/{reportId}/status")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<Void> updateReportStatus(
            @PathVariable Long reportId,
            @RequestParam ReportStatus newStatus) {

        expenseReportService.updateReportStatus(reportId, newStatus);
        return ResponseEntity.ok().build();
    }

    // 🔍 Filtra i Report PENDING sopra una determinata soglia (Query JPQL)
    @GetMapping("/pending-high-amount")
    public ResponseEntity<List<ExpenseReport>> getHighAmountPendingReports(
            @RequestParam Double threshold) {

        List<ExpenseReport> reports = expenseReportService.getHighAmountPendingReports(threshold);
        return ResponseEntity.ok(reports);
    }

    // 📥 Recupera tutti i Report dell'utente connesso
    @GetMapping
    public ResponseEntity<List<ExpenseReport>> getAllMyReports(Principal principal) {
        System.out.println("--- DIAGNOSTICA BACKEND ---");
        System.out.println("Utente connesso riconosciuto: " + (principal != null ? principal.getName() : "NESSUNO"));

        List<ExpenseReport> reports = expenseReportService.getReportsByUser(principal.getName());
        return ResponseEntity.ok(reports);
    }
}