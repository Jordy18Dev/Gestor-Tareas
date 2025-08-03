package com.proyecto.api.todolist_api.JWT;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.Authentication;


@Component
public class JwtUtils {

  @Value("${jwt.secret}")
  private String jwtSecret;

  @Value("${jwt.expiration}")
  private int jwtExpirationMs;

  // Genera token y firma
  public String generateToken(Authentication authentication) {
    String username = ((UserDetails) authentication.getPrincipal()).getUsername();
    byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
    return Jwts.builder()
        .setSubject(username)
        .setIssuedAt(new Date())
        .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
        .signWith(Keys.hmacShaKeyFor(keyBytes), SignatureAlgorithm.HS512)
        .compact();
  }

  // Extrae el username (subject) del token
  public String getUsernameFromToken(String token) {
    byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
    Claims claims = Jwts.parserBuilder()
        .setSigningKey(Keys.hmacShaKeyFor(keyBytes))
        .build()
        .parseClaimsJws(token)
        .getBody();
    return claims.getSubject();
  }

  // Valida que el token sea correcto y no expirado, y que el subject coincida
  public boolean validateToken(String token, UserDetails userDetails) {
    String username = getUsernameFromToken(token);
    byte[] keyBytes = jwtSecret.getBytes(StandardCharsets.UTF_8);
    try {
      Claims claims = Jwts.parserBuilder()
          .setSigningKey(Keys.hmacShaKeyFor(keyBytes))
          .build()
          .parseClaimsJws(token)
          .getBody();

      boolean notExpired = claims.getExpiration().after(new Date());
      return (username.equals(userDetails.getUsername()) && notExpired);
    } catch (Exception e) {
      // aquí puedes capturar JwtException, ExpiredJwtException, etc.
      return false;
    }
  }

}
