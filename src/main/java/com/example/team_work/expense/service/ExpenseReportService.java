package com.example.team_work.expense.service;

import com.example.team_work.expense.entity.ExpenseItem;
import com.example.team_work.expense.entity.ExpenseReport;
import com.example.team_work.expense.entity.ReportStatus;
import com.example.team_work.auth.entity.User;
import com.example.team_work.expense.repository.ExpenseItemRepository;
import com.example.team_work.expense.repository.ExpenseReportRepository;
import com.example.team_work.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("expenseService")
@RequiredArgsConstructor
public class ExpenseReportService {

    private final ExpenseReportRepository expenseReportRepository;
    private final ExpenseItemRepository expenseItemRepository;
    private final UserRepository userRepository;

    public boolean isOwner(Long reportId, String username) {
        return expenseReportRepository.findById(reportId)
                .map(report -> report.getUser().getUsername().equals(username))
                .orElse(false);
    }

    public List<ExpenseReport> getHighAmountPendingReports(Double threshold) {
        return expenseReportRepository.findPendingReportsExceedingAmount(threshold);
    }

    public ExpenseItem addItemToReport(Long reportId, ExpenseItem item, String username) {
        if (!isOwner(reportId, username)) {
            throw new SecurityException("You are not the owner of this expense report!");
        }

        ExpenseReport report = expenseReportRepository.findById(reportId)
                .orElseThrow(() -> new IllegalArgumentException("Expense report not found"));

        item.setExpenseReport(report);
        return expenseItemRepository.save(item);
    }

    public void updateReportStatus(Long reportId, ReportStatus newStatus) {
        ExpenseReport report = expenseReportRepository.findById(reportId)
                .orElseThrow(() -> new IllegalArgumentException("Expense report not found"));

        report.setStatus(newStatus);

        expenseReportRepository.save(report);
    }

    public ExpenseReport createReport(ExpenseReport report, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        report.setUser(user);
        return expenseReportRepository.save(report);
    }

    public List<ExpenseReport> getReportsByUser(String username) {
        return expenseReportRepository.findByUserUsername(username);
    }

}