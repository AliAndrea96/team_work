package com.example.team_work.controller;

import com.example.team_work.entity.ExpenseItem;
import com.example.team_work.entity.ExpenseReport;
import com.example.team_work.entity.ReportStatus;
import com.example.team_work.service.ExpenseReportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ExpenseReportController {

    private final ExpenseReportService expenseReportService;

    @PostMapping
    public ResponseEntity<ExpenseReport> createReport(
            @Valid @RequestBody ExpenseReport report,
            Principal principal) {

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
            @RequestParam ReportStatus nuovoStato) {

        expenseReportService.updateReportStatus(reportId, nuovoStato);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/pending-high-amount")
    public ResponseEntity<List<ExpenseReport>> getHighAmountPendingReports(
                                                                            @RequestParam Double soglia) {

        List<ExpenseReport> reports = expenseReportService.getHighAmountPendingReports(soglia);
        return ResponseEntity.ok(reports);
    }
}