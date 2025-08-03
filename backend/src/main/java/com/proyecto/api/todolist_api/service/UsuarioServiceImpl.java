package com.proyecto.api.todolist_api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proyecto.api.todolist_api.entities.Rol;
import com.proyecto.api.todolist_api.entities.Usuario;
import com.proyecto.api.todolist_api.repository.RolRepository;
import com.proyecto.api.todolist_api.repository.UsuarioRepository;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository; 
    @Autowired
    private RolRepository roleRepository; 
    @Autowired
    private PasswordEncoder passwordEncoder;  

    @Transactional(readOnly=true)
    @Override
    public List<Usuario> findAll() {
        return (List<Usuario>) usuarioRepository.findAll(); // Trae todos los usuarios 
    }

    

    @Transactional
    @Override
    public Usuario save(Usuario user) {
        Optional<Rol> userRol=roleRepository.findByNombre("ROL_USER"); 
        List<Rol>listRoles= new ArrayList<>(); 

        userRol.ifPresent(listRoles::add);// Si el rol existe entonces lo agregas a la lista de roles 

        if(user.isActivo()){// Si es admin entonces lo agrega a la lista de roles de ese usuario 
            Optional<Rol>rolAdmin=roleRepository.findByNombre("ROL_ADMIN"); 
            rolAdmin.ifPresent(listRoles::add);
        }
        user.setRoles(listRoles);//Agrega los roles al usuario 
        user.setContrasenia(passwordEncoder.encode(user.getContrasenia()));//Añade la contraseña del usuario 
        Usuario usuario = usuarioRepository.save(user); 
        return usuario; 

    }



    

    



 
}
