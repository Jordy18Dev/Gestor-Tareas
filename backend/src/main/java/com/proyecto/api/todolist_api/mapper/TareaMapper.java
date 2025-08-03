package com.proyecto.api.todolist_api.mapper;

import java.beans.JavaBean;
import java.util.Optional;

import javax.management.RuntimeMBeanException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.proyecto.api.todolist_api.entities.EstadoTarea;
import com.proyecto.api.todolist_api.entities.Tarea;
import com.proyecto.api.todolist_api.entities.Usuario;
import com.proyecto.api.todolist_api.repository.UsuarioRepository;

import dto.TareaDto;

@Component
public class TareaMapper {

    @Autowired
    private UsuarioRepository usuarioRepository; 
    
// Para devolver respuesta de la clase DTO 
    public Tarea dtoToEntity(TareaDto tareaDto){
        Tarea tarea = new Tarea(); 
        tarea.setId(tareaDto.getId());
        tarea.setTitulo(tareaDto.getTitulo());
        tarea.setDescripcion(tareaDto.getDescripcion());
        tarea.setFecha(tareaDto.getFecha());
        tarea.setHoraInicio(tareaDto.getHoraInicio());
        tarea.setHoraFin(tareaDto.getHoraFin());
        tarea.setEstado(tareaDto.getEstado()!=null? tareaDto.getEstado():EstadoTarea.PENDIENTE);

        if(tareaDto.getUsuarioTarea()!=null){
            Usuario usuario = usuarioRepository.findById(tareaDto.getUsuarioTarea())
            .orElseThrow(()->new RuntimeException("Usuario no encontrado"+tareaDto.getUsuarioTarea())); 
        tarea.setUsuarioTarea(usuario);
        }


        return tarea; 
    }

// Para devolver respuesta de la clase Entity
    public TareaDto entityToDto(Tarea tareaOptional) {
        TareaDto dto = new TareaDto();
        dto.setId(tareaOptional.getId());
        dto.setTitulo(tareaOptional.getTitulo());
        dto.setDescripcion(tareaOptional.getDescripcion());
        dto.setUsuarioTarea(tareaOptional.getUsuarioTarea() != null ? tareaOptional.getUsuarioTarea().getId() : null);
        dto.setFecha(tareaOptional.getFecha());
        dto.setHoraInicio(tareaOptional.getHoraInicio());
        dto.setHoraFin(tareaOptional.getHoraFin());
        dto.setEstado(tareaOptional.getEstado());
        return dto;
    }




}
