package gestionproyecto.services;

import gestionproyecto.dto.ReporteProyectoDto;
import gestionproyecto.entidades.Proyecto;
import gestionproyecto.entidades.Tarea;
import gestionproyecto.enums.EstadoTarea;
import gestionproyecto.repositorio.ProyectoRepositorio;
import gestionproyecto.repositorio.TareaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReporteService {

    @Autowired
    private ProyectoRepositorio proyectoRepositorio;

    @Autowired
    private TareaRepositorio tareaRepositorio;

    public ReporteProyectoDto generarReporte(Long proyectoId) {
        Proyecto proyecto = proyectoRepositorio.findById(proyectoId)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));

        List<Tarea> tareas = tareaRepositorio.findByProyectoId(proyectoId);

        ReporteProyectoDto reporte = new ReporteProyectoDto();
        reporte.setProyectoId(proyectoId);
        reporte.setNombreProyecto(proyecto.getNombre());
        reporte.setTotalTareas(tareas.size());

        // 1. Contar tareas por estado
        reporte.setTareasPendientes(tareas.stream().filter(t -> t.getEstado() == EstadoTarea.PENDIENTE).count());
        reporte.setTareasEnProgreso(tareas.stream().filter(t -> t.getEstado() == EstadoTarea.EN_PROGRESO).count());
        reporte.setTareasFinalizadas(tareas.stream().filter(t -> t.getEstado() == EstadoTarea.FINALIZADA).count());

        // 2. Contar tareas retrasadas (No finalizadas cuya fecha de vencimiento ya pasó)
        LocalDate hoy = LocalDate.now();
        long retrasadas = tareas.stream()
                .filter(t -> t.getEstado() != EstadoTarea.FINALIZADA)
                .filter(t -> {
                    // Si tu fechaVencimiento es String, la parseamos, si ya era LocalDate la usa directo
                    if (t.getFechaVencimiento() != null) {
                        try {
                            LocalDate fechaVenc = LocalDate.parse(t.getFechaVencimiento().toString());
                            return fechaVenc.isBefore(hoy);
                        } catch (Exception e) {
                            return false;
                        }
                    }
                    return false;
                }).count();
        reporte.setTareasRetrasadas(retrasadas);

        // 3. Calcular carga de trabajo/rendimiento (Puntos de historia por colaborador)
        Map<String, Integer> puntosPorColaborador = new HashMap<>();
        for (Tarea t : tareas) {
            if (t.getResponsable() != null) {
                String nombreCompleto = t.getResponsable().getNombre() + " " + t.getResponsable().getApellido();

                int puntos = 0;
                if (t.getPuntosHistoria() != null) {
                    try {
                        puntos = Integer.parseInt(t.getPuntosHistoria().toString());
                    } catch (Exception e) {
                        puntos = 0;
                    }
                }

                puntosPorColaborador.put(nombreCompleto, puntosPorColaborador.getOrDefault(nombreCompleto, 0) + puntos);
            }
        }
        reporte.setPuntosPorColaborador(puntosPorColaborador);

        return reporte;
    }
}