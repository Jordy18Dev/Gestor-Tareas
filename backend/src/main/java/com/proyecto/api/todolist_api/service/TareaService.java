package com.proyecto.api.todolist_api.service;

import java.util.List;
import java.util.Optional;

import com.proyecto.api.todolist_api.entities.Tarea;

public interface TareaService {

    List<Tarea> findAlList(); 
        
    Optional<Tarea> findById(Long id);

    Tarea save(Tarea tarea); 
    
    Optional<Tarea> update(Long id, Tarea tarea); 
    
    Optional<Tarea> delete(Long id); 

    List<Tarea> getTareasPorUsuarioId(Long id);
}
