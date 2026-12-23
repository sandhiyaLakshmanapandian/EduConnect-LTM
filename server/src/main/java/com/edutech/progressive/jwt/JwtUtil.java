package com.edutech.progressive.jwt;
 
import io.jsonwebtoken.Claims;

import io.jsonwebtoken.Jwts;

import io.jsonwebtoken.SignatureAlgorithm;

import io.jsonwebtoken.security.Keys;
 
import org.springframework.security.core.userdetails.UserDetails;

import org.springframework.stereotype.Component;
 
import java.nio.charset.StandardCharsets;

import java.security.Key;

import java.util.Date;
 
@Component

public class JwtUtil {
 
    private final String secret =

            "secretKey000000000000000000000000";
 
    private final Key key = Keys.hmacShaKeyFor(

            secret.getBytes(StandardCharsets.UTF_8));
 
    private final int expiration = 86400;
 
    public String generateToken(String username) {
 
        return Jwts.builder()

                .setSubject(username)

                .setIssuedAt(new Date())

                .setExpiration(

                    new Date(System.currentTimeMillis()

                            + expiration * 1000L))

                .signWith(key, SignatureAlgorithm.HS256)

                .compact();

    }
 
    public Claims extractAllClaims(String token) {
 
        return Jwts.parserBuilder()

                .setSigningKey(key)

                .build()

                .parseClaimsJws(token)

                .getBody();

    }
 
    public String extractUsername(String token) {

        return extractAllClaims(token).getSubject();

    }
 
    public boolean isTokenExpired(String token) {

        return extractAllClaims(token)

                .getExpiration()

                .before(new Date());

    }
 
    public boolean validateToken(

            String token, UserDetails userDetails) {
 
        return extractUsername(token)

                .equals(userDetails.getUsername())
&& !isTokenExpired(token);

    }

}
 