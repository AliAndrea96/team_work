package com.example.team_work.auth.service;

import com.example.team_work.auth.dto.UserRegisterDto;
import com.example.team_work.auth.entity.User;
import com.example.team_work.auth.repository.UserRepository;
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

    public String register(UserRegisterDto registerDto) {

        if (userRepository.findByUsername(registerDto.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username già in uso!");
        }

        User user = new User();
        user.setUsername(registerDto.getUsername());

        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        user.setRole(registerDto.getRole());

        userRepository.save(user);
        return "Utente registrato con successo!";
    }

    public Map<String, String> login(String username, String password) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Utente non trovato nel sistema"));

        String token = jwtService.generateToken(user);

        return Map.of("token", token);
    }
}