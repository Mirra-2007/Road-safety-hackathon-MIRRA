package com.roadresq.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtService {
    private final SecretKey key;
    private final long expirationMs;

    public JwtService(@Value("${app.jwt.secret}") String secret,
                      @Value("${app.jwt.expiration-ms}") long expirationMs) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expirationMs = expirationMs;
    }

    public String generateToken(UserDetails userDetails, String role, Long userId, String name) {
        Date now = new Date();
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .claim("role", role)
                .claim("uid", userId)
                .claim("name", name)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expirationMs))
                .signWith(key)
                .compact();
    }

    public String extractUsername(String token) { return parse(token).getPayload().getSubject(); }
    public String extractRole(String token) { Object r = parse(token).getPayload().get("role"); return r == null ? null : r.toString(); }
    public boolean isValid(String token, UserDetails userDetails) {
        try { return extractUsername(token).equals(userDetails.getUsername()) && !isExpired(token); }
        catch (JwtException | IllegalArgumentException e) { return false; }
    }
    private boolean isExpired(String token) { return parse(token).getPayload().getExpiration().before(new Date()); }
    private Jws<Claims> parse(String token) { return Jwts.parser().verifyWith(key).build().parseSignedClaims(token); }
}
