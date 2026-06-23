package com.example.team_work.expense.controller;

import com.example.team_work.expense.dto.ExpenseReportDto;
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

    @PostMapping
    public ResponseEntity<ExpenseReport> createReport(
            @Valid @RequestBody ExpenseReportDto reportDto,
            Principal principal) {

        ExpenseReport report = new ExpenseReport();

        report.setTitle(reportDto.getTitoloTrasferta());

        ExpenseReport savedReport = expenseReportService.createReport(report, principal.getName());
        return ResponseEntity.ok(savedReport);
    }

    @PostMapping("/{reportId}/items")
    @PreAuthorize("@expenseReportService.isOwner(#reportId, principal.username)")
    public ResponseEntity<ExpenseItem> addItemToReport(
            @PathVariable Long reportId,
            @Valid @RequestBody ExpenseItem item,
            Principal principal) {

        ExpenseItem savedItem = expenseReportService.addItemToReport(reportId, item, principal.getName());
        return ResponseEntity.ok(savedItem);
    }

    @PutMapping("/{reportId}/status")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<Void> updateReportStatus(
            @PathVariable Long reportId,
            @RequestParam ReportStatus newStatus) {

        expenseReportService.updateReportStatus(reportId, newStatus);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/pending-high-amount")
    public ResponseEntity<List<ExpenseReport>> getHighAmountPendingReports(
            @RequestParam Double threshold) {

        List<ExpenseReport> reports = expenseReportService.getHighAmountPendingReports(threshold);
        return ResponseEntity.ok(reports);
    }

    // 📥 Endpoint di test con stampa diagnostica nel terminale (Doppione rimosso!)
    @GetMapping
    public ResponseEntity<List<ExpenseReport>> getAllMyReports(Principal principal) {
        System.out.println("--- DIAGNOSTICA BACKEND ---");
        System.out.println("Utente connesso riconosciuto: " + (principal != null ? principal.getName() : "NESSUNO"));

        List<ExpenseReport> reports = expenseReportService.getReportsByUser(principal.getName());
        return ResponseEntity.ok(reports);
    }
}