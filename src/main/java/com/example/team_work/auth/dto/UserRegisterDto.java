package com.example.team_work.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data; // ⬅️ Importiamo Lombok

@Data
public class UserRegisterDto {

    @NotBlank(message = "Lo username non può essere vuoto")
    private String username;

    @NotBlank(message = "La password non può essere vuota")
    @Size(min = 6, message = "La password deve avere almeno 6 caratteri")
    private String password;

    @NotBlank(message = "Il ruolo non può essere vuoto")
    private String role;
}