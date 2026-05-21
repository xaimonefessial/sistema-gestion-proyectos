package gestionproyecto.dto;

import java.util.Map;

public class ReporteProyectoDto {
    private Long proyectoId;
    private String nombreProyecto;
    private long totalTareas;
    private long tareasPendientes;
    private long tareasEnProgreso;
    private long tareasFinalizadas;
    private long tareasRetrasadas;
    private Map<String, Integer> puntosPorColaborador; // Nombre -> Total Puntos Agile

    // Getters y Setters
    public Long getProyectoId() { return proyectoId; }
    public void setProyectoId(Long proyectoId) { this.proyectoId = proyectoId; }
    public String getNombreProyecto() { return nombreProyecto; }
    public void setNombreProyecto(String nombreProyecto) { this.nombreProyecto = nombreProyecto; }
    public long getTotalTareas() { return totalTareas; }
    public void setTotalTareas(long totalTareas) { this.totalTareas = totalTareas; }
    public long getTareasPendientes() { return tareasPendientes; }
    public void setTareasPendientes(long tareasPendientes) { this.tareasPendientes = tareasPendientes; }
    public long getTareasEnProgreso() { return tareasEnProgreso; }
    public void setTareasEnProgreso(long tareasEnProgreso) { this.tareasEnProgreso = tareasEnProgreso; }
    public long getTareasFinalizadas() { return tareasFinalizadas; }
    public void setTareasFinalizadas(long tareasFinalizadas) { this.tareasFinalizadas = tareasFinalizadas; }
    public long getTareasRetrasadas() { return tareasRetrasadas; }
    public void setTareasRetrasadas(long tareasRetrasadas) { this.tareasRetrasadas = tareasRetrasadas; }
    public Map<String, Integer> getPuntosPorColaborador() { return puntosPorColaborador; }
    public void setPuntosPorColaborador(Map<String, Integer> puntosPorColaborador) { this.puntosPorColaborador = puntosPorColaborador; }
}