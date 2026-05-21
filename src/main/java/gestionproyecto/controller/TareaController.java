package gestionproyecto.controller;

import gestionproyecto.dto.TareaDto;
import gestionproyecto.entidades.Tarea;
import gestionproyecto.services.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tareas")
@CrossOrigin(origins = "http://localhost:8000")
public class TareaController {

    @Autowired
    private TareaService tareaService;

    // 1. Endpoint para crear una tarea usando el DTO unificado
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody TareaDto dto) {
        try {
            // El servicio se encarga de convertir strings a números/fechas internamente
            Tarea nuevaTarea = tareaService.crearTarea(dto);
            return ResponseEntity.ok(nuevaTarea);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // 2. Endpoint para listar tareas de un proyecto específico (Para el Kanban)
    @GetMapping("/proyecto/{proyectoId}")
    public ResponseEntity<List<Tarea>> listarPorProyecto(@PathVariable Long proyectoId) {
        return ResponseEntity.ok(tareaService.listarPorProyecto(proyectoId));
    }

    // 3. Endpoint para actualizar el estado moviendo tarjetas en el Kanban
    @PutMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Long id, @RequestParam String estado) {
        try {
            Tarea tareaActualizada = tareaService.actualizarEstado(id, estado);
            return ResponseEntity.ok(tareaActualizada);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}