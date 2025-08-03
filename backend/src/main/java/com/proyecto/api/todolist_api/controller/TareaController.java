package com.proyecto.api.todolist_api.controller;


import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.api.todolist_api.entities.Tarea;
import com.proyecto.api.todolist_api.entities.Usuario;
import com.proyecto.api.todolist_api.mapper.TareaMapper;
import com.proyecto.api.todolist_api.repository.UsuarioRepository;
import com.proyecto.api.todolist_api.service.TareaService;

import dto.TareaDto;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/tareas")
public class TareaController {

    @Autowired
    private TareaService tareaService;
    @Autowired
    private TareaMapper tareaMapper;
   @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public ResponseEntity<List<TareaDto>> findAll(Authentication auth) {
        String username = auth.getName();
        Usuario usuario = usuarioRepository.findByUsuario(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Long usuarioId = usuario.getId();

        List<Tarea> tareas = tareaService.getTareasPorUsuarioId(usuarioId);
        List<TareaDto> dtos = tareas.stream()
                .map(tareaMapper::entityToDto)
                .toList();
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id, Authentication auth) {
        String username = auth.getName();
        Usuario usuario = usuarioRepository.findByUsuario(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Optional<Tarea> tareaOptional = tareaService.findById(id);
        if (tareaOptional.isEmpty() || !tareaOptional.get().getUsuarioTarea().getId().equals(usuario.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "No tienes permiso para ver esta tarea"));
        }
        TareaDto dto = tareaMapper.entityToDto(tareaOptional.get());
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody TareaDto tareaDto, BindingResult result, Authentication auth) {
        if (result.hasFieldErrors()) {
            return validation(result);
        }
        Usuario usuario = usuarioRepository.findByUsuario(auth.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        tareaDto.setUsuarioTarea(usuario.getId());
        Tarea tarea = tareaMapper.dtoToEntity(tareaDto);
        Tarea nuevaTarea = tareaService.save(tarea);
        TareaDto dto = tareaMapper.entityToDto(nuevaTarea);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody TareaDto tareaDto, BindingResult result, Authentication auth) {
        if (result.hasFieldErrors()) {
            return validation(result);
        }
        Usuario usuario = usuarioRepository.findByUsuario(auth.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Optional<Tarea> tareaExistente = tareaService.findById(id);
        if (tareaExistente.isEmpty() || !tareaExistente.get().getUsuarioTarea().getId().equals(usuario.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "No tienes permiso para modificar esta tarea"));
        }
        tareaDto.setUsuarioTarea(usuario.getId());
        Tarea tarea = tareaMapper.dtoToEntity(tareaDto);
        Optional<Tarea> tareaActualizada = tareaService.update(id, tarea);
        return tareaActualizada
                .map(t -> ResponseEntity.ok(tareaMapper.entityToDto(t)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, Authentication auth) {
        Usuario usuario = usuarioRepository.findByUsuario(auth.getName())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Optional<Tarea> tareaExistente = tareaService.findById(id);
        if (tareaExistente.isEmpty() || !tareaExistente.get().getUsuarioTarea().getId().equals(usuario.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("error", "No tienes permiso para eliminar esta tarea"));
        }
        tareaService.delete(id);
        return ResponseEntity.ok().build();
    }

    private ResponseEntity<?> validation(BindingResult result) {
        Map<String, String> errores = new HashMap<>();
        result.getFieldErrors().forEach(err ->
                errores.put(err.getField(), "el campo " + err.getField() + " " + err.getDefaultMessage())
        );
        return ResponseEntity.badRequest().body(errores);
    }


    /* private ResponseEntity<?> validation(BindingResult result){

        Map<String,String> errores = new HashMap<>(); 
        
        result.getFieldErrors().forEach(err->{
            errores.put(err.getField(),"el campo"+err.getField()+" "+err.getDefaultMessage()); 
        });

        return ResponseEntity.badRequest().body(errores); 
    } */




}
