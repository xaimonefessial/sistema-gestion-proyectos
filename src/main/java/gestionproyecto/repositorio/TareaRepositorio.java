package gestionproyecto.repositorio;

import gestionproyecto.entidades.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List; // Importación obligatoria para que reconozca List

@Repository
public interface TareaRepositorio extends JpaRepository<Tarea, Long> {

    // Al declarar este método, Spring busca automáticamente por la columna proyecto_id en MySQL
    List<Tarea> findByProyectoId(Long proyectoId);
}