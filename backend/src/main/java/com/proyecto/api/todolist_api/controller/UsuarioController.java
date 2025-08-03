package com.proyecto.api.todolist_api.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.api.todolist_api.entities.Usuario;
import com.proyecto.api.todolist_api.mapper.UsuarioMapper;
import com.proyecto.api.todolist_api.service.UsuarioService;

import dto.UsuarioDto;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService; 
    @Autowired
    private UsuarioMapper usuarioMapper;    
    
    @GetMapping
    public ResponseEntity< List<UsuarioDto> >findAll(){

        List<Usuario> usuario = usuarioService.findAll(); 
        List<UsuarioDto> dtos= usuario.stream()
                                     .map(usuarioMapper::entityToDto)
                                     .toList(); 

        return ResponseEntity.ok(dtos);
        
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid // Activa las validaciones internas en la clase entity(Usuario)
    @RequestBody UsuarioDto userDto//Espera un Json en el Body y lo convierte a un objeto Usuario
    , BindingResult result){//Objeto que contiene los errores si la validación falla 
        if(result.hasFieldErrors()){// Si se encuentran errores 
            return validation(result);// retorna lo que hay en el otro metodo 
        }
        
        Usuario user = usuarioMapper.dtoToEntity(userDto); 
        Usuario usuarioGuardado = usuarioService.save(user); 
        UsuarioDto usuarioFinal= usuarioMapper.entityToDto(usuarioGuardado); 

        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioFinal);
        
    }

    private ResponseEntity<?> validation(BindingResult result) {
        Map<String,String> errors= new HashMap<>(); 

        result.getFieldErrors().forEach(err->{
            errors.put(err.getField(), "El campo: "+err.getField()+" "+err.getDefaultMessage());
        });

        return ResponseEntity.badRequest().body(errors); 

    }


}

