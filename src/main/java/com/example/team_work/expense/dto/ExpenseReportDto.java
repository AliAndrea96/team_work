package com.example.team_work.expense.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ExpenseReportDto {

    @NotBlank(message = "Il titolo della trasferta non può essere vuoto")
    private String titoloTrasferta;
}