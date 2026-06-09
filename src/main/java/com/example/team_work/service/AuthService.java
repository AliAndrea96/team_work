package com.example.team_work.service;

import com.example.team_work.entity.User;
import com.example.team_work.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    // 👤 Metodo per registrare un nuovo utente nel sistema
    public String register(User user) {
        // Controllo preventivo per evitare duplicati sul database
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username già in uso!");
        }

        // Cripta la password prima di salvarla
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return "Utente registrato con successo!";
    }

    // 🔑 Metodo per autenticare l'utente e generare il token di accesso
    public Map<String, String> login(String username, String password) {
        // 1. Controlla se le credenziali sono corrette
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        // 2. Recupera l'utente dal database
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utente non trovato nel sistema"));

        // 3. Genera il token JWT
        String token = jwtService.generateToken(user);

        // 4. Restituisce il token in una mappa JSON
        return Map.of("token", token);
    }
}