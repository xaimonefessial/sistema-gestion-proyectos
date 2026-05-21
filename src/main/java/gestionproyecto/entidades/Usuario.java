package gestionproyecto.entidades;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import gestionproyecto.enums.Rol;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Rol rol = Rol.COLABORADOR;

    @OneToMany(mappedBy = "gestor")
    @JsonIgnoreProperties({"gestor", "tareas"})
    private List<Proyecto> proyectosGestionados = new ArrayList<>();

    @OneToMany(mappedBy = "responsable")
    @JsonIgnoreProperties({"responsable", "proyecto"})
    private List<Tarea> tareasAsignadas = new ArrayList<>();
}