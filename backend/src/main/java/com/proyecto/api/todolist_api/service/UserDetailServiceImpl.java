package com.proyecto.api.todolist_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.proyecto.api.todolist_api.entities.Usuario;
import com.proyecto.api.todolist_api.repository.UsuarioRepository;

@Service
public class UserDetailServiceImpl implements UserDetailsService{

      @Autowired private UsuarioRepository repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
     Usuario usuario = repo.findByUsuario(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        // Usa el builder de org.springframework.security.core.userdetails.User
        return org.springframework.security.core.userdetails.User
            .withUsername(usuario.getUsuario())
            .password(usuario.getContrasenia())
            .roles("USER") // o extrae de usuario.getRoles() si lo deseas
            .build();
    }
}
