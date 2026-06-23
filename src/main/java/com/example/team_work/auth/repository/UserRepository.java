package com.example.team_work.auth.repository;

import com.example.team_work.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Metodo derivato per cercare un utente tramite il suo username
    Optional<User> findByUsername(String username);
}