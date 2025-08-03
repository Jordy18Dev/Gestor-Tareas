package com.proyecto.api.todolist_api.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.proyecto.api.todolist_api.entities.Rol;


public interface RolRepository extends CrudRepository<Rol,Long>
{

    Optional<Rol> findByNombre(String nombre);
    
}
