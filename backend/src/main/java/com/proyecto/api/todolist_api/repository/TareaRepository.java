package com.proyecto.api.todolist_api.repository;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.proyecto.api.todolist_api.entities.Tarea;

public interface TareaRepository extends CrudRepository<Tarea,Long>{

    List<Tarea> findByUsuarioTarea_Id(Long usuarioId);


}
