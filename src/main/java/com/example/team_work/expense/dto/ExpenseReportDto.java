package com.example.team_work.expense.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ExpenseReportDto {

    @NotBlank(message = "Il titolo della trasferta non può essere vuoto")
    @JsonProperty("titoloTrasferta") // 🌐 Forza Jackson a leggere questa chiave esatta da Angular
    private String titoloTrasferta;
}