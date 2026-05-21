package gestionproyecto.entidades;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import gestionproyecto.enums.EstadoTarea;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "tareas")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Tarea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String titulo;

    private String descripcion;
    private LocalDate fechaVencimiento;

    @Enumerated(EnumType.STRING)
    private EstadoTarea estado = EstadoTarea.PENDIENTE;

    private Integer puntosHistoria;

    @ManyToOne
    @JoinColumn(name = "proyecto_id")
    @JsonIgnoreProperties({"tareas", "gestor"})
    private Proyecto proyecto;

    @ManyToOne
    @JoinColumn(name = "responsable_id")
    @JsonIgnoreProperties({"tareasAsignadas", "proyectosGestionados", "password"})
    private Usuario responsable;
}