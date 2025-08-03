package com.proyecto.api.todolist_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.proyecto.api.todolist_api.entities.Tarea;
import com.proyecto.api.todolist_api.repository.TareaRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TareaImpl implements TareaService{

    @Autowired
    private TareaRepository repository; 
      


    @Transactional(readOnly = true)
    @Override
    public List<Tarea> findAlList() {
        
        return (List<Tarea>) repository.findAll(); 
    }

    
    @Transactional(readOnly = true)
    @Override
    public Optional<Tarea> findById(Long id) {
        return repository.findById(id); 
    }

    
    @Transactional
    @Override
    public Tarea save(Tarea tarea) {
        return repository.save(tarea); 
        
    }

    @Transactional
    @Override
    public Optional<Tarea> update(Long id, Tarea tarea) {
        
        Optional<Tarea> tareaId=repository.findById(id); //Si encuentra el id te devuelve un tarea
        if(tareaId.isPresent()){
            Tarea tare=tareaId.orElseThrow();
             tare.setTitulo(tarea.getTitulo());
             tare.setDescripcion(tarea.getDescripcion());
             tare.setFecha(tarea.getFecha());
             tare.setHoraInicio(tarea.getHoraInicio());
             tare.setUsuarioTarea(tarea.getUsuarioTarea());
             tare.setHoraFin(tarea.getHoraFin());
             tare.setEstado(tarea.getEstado());

            return Optional.of(repository.save(tare)); 
        }

        return tareaId; // Si no lo encuentra te devuele el optional, osea el mensaje de error 


    }

    @Transactional
    @Override
    public Optional<Tarea> delete(Long id) {
        Optional<Tarea> deleteId=repository.findById(id);
        if(deleteId.isPresent()){
            Tarea tar=deleteId.orElseThrow(); 
            repository.delete(tar);
            
        }
        
        return deleteId; 
    }


    @Override
    public List<Tarea> getTareasPorUsuarioId(Long id) {
        
        return repository.findByUsuarioTarea_Id(id);

    }

}
