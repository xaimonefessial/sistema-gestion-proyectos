package gestionproyecto.controller;

import gestionproyecto.dto.ReporteProyectoDto;
import gestionproyecto.services.ReporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin(origins = "http://localhost:8000")
public class ReporteController {

    @Autowired
    private ReporteService reporteService;

    @GetMapping("/proyecto/{proyectoId}")
    public ResponseEntity<?> obtenerReporte(@PathVariable Long proyectoId) {
        try {
            ReporteProyectoDto reporte = reporteService.generarReporte(proyectoId);
            return ResponseEntity.ok(reporte);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}