package com.proyecto.api.todolist_api.entities;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "Tareas")
public class Tarea {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id; 

    
    private String titulo; 

    
    private String descripcion; 

    // Fecha y Horas
    private LocalDate fecha;

    private LocalTime horaInicio;

    private LocalTime horaFin;
    
    @ManyToOne
    @JoinColumn(name="usuario_id", nullable = false)// Dentro de esta tabla se creara una columna "usuario_id"
    private Usuario usuarioTarea;// Esta apunta al id del usuario

    private EstadoTarea estado=EstadoTarea.PENDIENTE; 
    
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Usuario getUsuarioTarea() {
        return usuarioTarea;
    }

    public void setUsuarioTarea(Usuario usuarioTarea) {
        this.usuarioTarea=usuarioTarea; 

    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(LocalTime horaFin) {
        this.horaFin = horaFin;
    }

    public EstadoTarea getEstado() {
        return estado;
    }

    public void setEstado(EstadoTarea estado) {
        this.estado = (estado!=null)?estado:EstadoTarea.PENDIENTE;// Si lo que recibe en el constructor no es nullo, se le asigna el estado que pasa por el constructor, caso contrario se pasa "PENDIENTE" por defecto 
    } 



}
