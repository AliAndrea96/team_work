package com.example.team_work.expense.dto;

import com.example.team_work.expense.entity.ItemCategory;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ExpenseItemDto {

    @NotNull(message = "La categoria è obbligatoria")
    @JsonProperty("categoria") // 🌐 Forza la lettura da Postman/Angular in italiano
    private ItemCategory categoria;

    @NotNull(message = "L'importo è obbligatorio")
    @Min(value = 0, message = "L'importo non può essere negativo")
    @JsonProperty("importo") // 🌐 Forza la lettura da Postman/Angular in italiano
    private Double importo;
}