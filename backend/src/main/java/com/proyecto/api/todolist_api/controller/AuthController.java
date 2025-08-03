package com.proyecto.api.todolist_api.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.api.todolist_api.JWT.JwtUtils;

import dto.UsuarioDto;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
@Autowired
  private AuthenticationManager authenticationManager;

  @Autowired
  private JwtUtils jwtUtils;

  @PostMapping("/login")
  public ResponseEntity<?> login(@RequestBody UsuarioDto usuarioDto) {
    // 1) Autenticar con usuario y contraseña
    Authentication authentication = authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(
        usuarioDto.getUsuario(),
        usuarioDto.getContrasenia()
      )
    );

    // 2) Generar el token JWT a partir del Authentication
    String jwt = jwtUtils.generateToken(authentication);

    // 3) Devolverlo (puedes envolverlo en un objeto DTO si quieres)
    return ResponseEntity.ok(Map.of("token", jwt));
  }

}
