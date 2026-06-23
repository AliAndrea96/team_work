package com.example.team_work.auth.config;

import com.example.team_work.auth.service.JwtService;
import com.example.team_work.auth.service.CustomUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {

        // 1. Estrae l'header Authorization dalla richiesta HTTP
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String username;

        // 2. Verifica se l'header è vuoto o se non inizia con "Bearer "
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 3. Estrae il token tagliando la parola "Bearer " (lunga 7 caratteri)
        jwt = authHeader.substring(7);
        username = jwtService.extractUsername(jwt);

        // 4. Se lo username è valido e l'utente non è ancora autenticato nel contesto
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);

            // 5. Se il token è valido, popola il SecurityContextHolder con le autorità
            if (jwtService.isTokenValid(jwt, userDetails.getUsername())) {
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Salva l'utente autenticato nel contesto di Spring Security
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // Continua la catena dei filtri
        filterChain.doFilter(request, response);
    }
}