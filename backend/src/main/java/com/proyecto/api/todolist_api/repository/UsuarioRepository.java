package com.proyecto.api.todolist_api.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.proyecto.api.todolist_api.entities.Rol;
import com.proyecto.api.todolist_api.entities.Usuario;
import java.util.List;


public interface UsuarioRepository extends CrudRepository <Usuario,Long>{
        
        Optional<Usuario> findByUsuario(String usuario);

}
