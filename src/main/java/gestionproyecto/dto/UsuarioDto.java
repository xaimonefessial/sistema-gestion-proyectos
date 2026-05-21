package gestionproyecto.dto;

import gestionproyecto.enums.Rol;
import lombok.Data;

@Data
public class UsuarioDto{
    private String nombre;
    private String apellido;
    private String email;
    private String password;
    private Rol rol;
}