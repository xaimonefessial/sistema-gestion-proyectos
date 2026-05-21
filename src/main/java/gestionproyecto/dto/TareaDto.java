package gestionproyecto.dto;

public class TareaDto {
    private String titulo;
    private String descripcion;
    private String fechaVencimiento; // Cambiado a String
    private String puntosHistoria;   // Cambiado a String
    private Long proyectoId;
    private Long responsableId;

    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(String fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
    public String getPuntosHistoria() { return puntosHistoria; }
    public void setPuntosHistoria(String puntosHistoria) { this.puntosHistoria = puntosHistoria; }
    public Long getProyectoId() { return proyectoId; }
    public void setProyectoId(Long proyectoId) { this.proyectoId = proyectoId; }
    public Long getResponsableId() { return responsableId; }
    public void setResponsableId(Long responsableId) { this.responsableId = responsableId; }
}