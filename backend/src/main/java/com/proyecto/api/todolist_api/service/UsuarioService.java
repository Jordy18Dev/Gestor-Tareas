package com.proyecto.api.todolist_api.service;

import java.util.List;

import com.proyecto.api.todolist_api.entities.Usuario;

public interface UsuarioService {


    List<Usuario>findAll(); // Econtrar usuarios 
    Usuario save(Usuario user); //Guardar todos los usuarios 




}


