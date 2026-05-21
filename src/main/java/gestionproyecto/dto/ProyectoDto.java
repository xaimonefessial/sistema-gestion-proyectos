package gestionproyecto.dto;

import gestionproyecto.enums.Metodologia;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ProyectoDto {
    private String nombre;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Metodologia metodologia;
    private Long gestorId;
}