package gestionproyecto.services;

import gestionproyecto.dto.TareaDto;
import gestionproyecto.entidades.Proyecto;
import gestionproyecto.entidades.Tarea;
import gestionproyecto.enums.EstadoTarea; // Usamos tu enum exacto
import gestionproyecto.entidades.Usuario;
import gestionproyecto.repositorio.ProyectoRepositorio;
import gestionproyecto.repositorio.TareaRepositorio;
import gestionproyecto.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareaRepositorio tareaRepositorio;

    @Autowired
    private ProyectoRepositorio proyectoRepositorio;

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    public Tarea crearTarea(TareaDto dto) {
        Proyecto proyecto = proyectoRepositorio.findById(dto.getProyectoId())
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));

        Usuario responsable = usuarioRepositorio.findById(dto.getResponsableId())
                .orElseThrow(() -> new RuntimeException("Usuario responsable no encontrado"));

        Tarea tarea = new Tarea();
        tarea.setTitulo(dto.getTitulo());
        tarea.setDescripcion(dto.getDescripcion());

        // Convertimos el String del DTO a LocalDate al vuelo para la entidad
        if (dto.getFechaVencimiento() != null && !dto.getFechaVencimiento().isEmpty()) {
            tarea.setFechaVencimiento(LocalDate.parse(dto.getFechaVencimiento()));
        }

        // Convertimos el String del DTO a Integer al vuelo para la entidad
        if (dto.getPuntosHistoria() != null && !dto.getPuntosHistoria().isEmpty()) {
            tarea.setPuntosHistoria(Integer.parseInt(dto.getPuntosHistoria()));
        }

        tarea.setProyecto(proyecto);
        tarea.setResponsable(responsable);

        // Toda tarea nueva arranca en PENDIENTE en el Kanban (usando tu Enum EstadoTarea)
        tarea.setEstado(EstadoTarea.PENDIENTE);

        return tareaRepositorio.save(tarea);
    }

    public List<Tarea> listarPorProyecto(Long proyectoId) {
        return tareaRepositorio.findByProyectoId(proyectoId);
    }

    public Tarea actualizarEstado(Long tareaId, String nuevoEstado) {
        Tarea tarea = tareaRepositorio.findById(tareaId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada"));

        // Cambiamos el estado usando tu Enum EstadoTarea
        tarea.setEstado(EstadoTarea.valueOf(nuevoEstado.toUpperCase()));
        return tareaRepositorio.save(tarea);
    }
}