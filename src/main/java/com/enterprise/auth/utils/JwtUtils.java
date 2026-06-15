package com.enterprise.auth.utils;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {

    // Kunci rahasia minimal 32 karakter untuk algoritma HS256
    private final String SECRET = "kunci_rahasia_sangat_panjang_dan_aman_sekali_12345678901234567890";

    // Method untuk mengubah string biasa menjadi objek Key kriptografi yang valid
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }

    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // Berlaku 1 jam
                .signWith(getSigningKey(), SignatureAlgorithm.HS256) // Menggunakan objek Key
                .compact();
    }
}
