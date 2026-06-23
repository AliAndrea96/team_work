package com.example.team_work.auth.service;

import com.example.team_work.auth.entity.User;
import com.example.team_work.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Cerca l'utente nel database tramite il repository
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Utente non trovato con username: " + username));

        // 2. Restituisce l'oggetto UserDetails nativo richiesto da Spring Security
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole()) // ⬅️ Sostituito .authorities() con .roles() per gestire il prefisso automaticamente
                .build(); // ⬅️ Nota: i metodi come accountExpired(false) sono già falsi di default con il build() pulito
    }
}