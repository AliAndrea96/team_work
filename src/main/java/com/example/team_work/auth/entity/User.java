package com.example.team_work.auth.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Lo username non può essere vuoto")
    @Column(unique = true, nullable = false)
    private String username;

    @NotBlank(message = "La password non può essere vuota")
    @Column(nullable = false)
    private String password;

    @NotBlank(message = "Il ruolo non può essere vuoto")
    @Column(nullable = false)
    private String role;
}