package dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class UsuarioDto {

    private Long id; 

    @NotEmpty(message = "{NotEmpty.user.usuario}")
    @Size(min=5,max=10)
    private String usuario;

    @Size(min=5,max=10)
    @NotEmpty(message = "{NotEmpty.user.contrasenia}")
    private String contrasenia; 

    private boolean activo=false; // no es admin por defecto

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }





    
}
