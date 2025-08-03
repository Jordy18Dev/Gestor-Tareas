package com.proyecto.api.todolist_api.mapper;

import org.springframework.stereotype.Component;

import com.proyecto.api.todolist_api.entities.Usuario;

import dto.UsuarioDto;

@Component
public class UsuarioMapper {

    // Para devolver respuesta de la clase DTO 
    public  Usuario dtoToEntity(UsuarioDto usuarioDto){
        Usuario user = new Usuario(); 
        user.setUsuario(usuarioDto.getUsuario());
        user.setContrasenia(usuarioDto.getContrasenia());
        user.setActivo(usuarioDto.isActivo());

        return user; 
    }



    //para devolver repuestas de la clase Usuario 
    public UsuarioDto entityToDto(Usuario usuario){
        UsuarioDto userdto = new UsuarioDto(); 
        userdto.setUsuario(usuario.getUsuario());
        userdto.setContrasenia(null);
        userdto.setActivo(usuario.isActivo());

        return userdto; 
    }


}
