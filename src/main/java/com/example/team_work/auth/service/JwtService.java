package com.example.team_work.auth.service;

import com.example.team_work.auth.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm; // ⬅️ Ritornato l'import dell'algoritmo
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key; // ⬅️ Ritornato a Key generica
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    // 🔑 Chiave segreta statica per firmare i token (minimo 256 bit)
    private static final String SECRET_KEY = "la_tua_chiave_segreta_statica_molto_lunga_e_sicura_per_il_progetto";

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
    }

    // 👤 Estrae lo username dal token
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // 🎟️ Genera il token inserendo il ruolo come claim personalizzato
    public String generateToken(User user) {
        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("role", user.getRole()); // ⬅️ Reinserita la mappa per i claim

        return Jwts.builder()
                .setClaims(extraClaims) // ⬅️ Sincronizzato con la vecchia versione
                .setSubject(user.getUsername()) // ⬅️ Sincronizzato con la vecchia versione
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) // ⬅️ Specifichiamo l'algoritmo esplicitamente
                .compact();
    }

    // 🛡️ Verifica se il token è valido per quell'utente
    public boolean isTokenValid(String token, String username) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder() // ⬅️ Ripristinato parserBuilder()
                .setSigningKey(getSigningKey()) // ⬅️ Ripristinato setSigningKey()
                .build()
                .parseClaimsJws(token) // ⬅️ Ripristinato parseClaimsJws()
                .getBody(); // ⬅️ Ripristinato getBody()
    }
}