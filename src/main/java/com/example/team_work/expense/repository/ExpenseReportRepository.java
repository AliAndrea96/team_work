package com.example.team_work.expense.repository;

import com.example.team_work.expense.entity.ExpenseReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ExpenseReportRepository extends JpaRepository<ExpenseReport, Long> {

    @Query("SELECT r FROM ExpenseReport r JOIN r.items i " +
            "WHERE r.status = com.example.team_work.expense.entity.ReportStatus.PENDING " +
            "GROUP BY r " +
            "HAVING SUM(i.amount) > :threshold")
    List<ExpenseReport> findPendingReportsExceedingAmount(@Param("threshold") Double threshold);

    List<ExpenseReport> findByUserUsername(String username);
}