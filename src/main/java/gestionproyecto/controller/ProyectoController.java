package gestionproyecto.controller;

import gestionproyecto.dto.ProyectoDto;
import gestionproyecto.entidades.Proyecto;
import gestionproyecto.entidades.Usuario;
import gestionproyecto.services.ProyectoService;
import gestionproyecto.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
@CrossOrigin(origins = "http://localhost:8000", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})

public class ProyectoController {

    @Autowired
    private ProyectoService proyectoService;

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<?> crearProyecto(@RequestBody ProyectoDto dto) {
        Usuario gestor = usuarioService.buscarPorId(dto.getGestorId())
                .orElseThrow(() -> new RuntimeException("Gestor no encontrado"));

        Proyecto proyecto = new Proyecto();
        proyecto.setNombre(dto.getNombre());
        proyecto.setDescripcion(dto.getDescripcion());
        proyecto.setFechaInicio(dto.getFechaInicio());
        proyecto.setFechaFin(dto.getFechaFin());
        proyecto.setMetodologia(dto.getMetodologia());
        proyecto.setGestor(gestor);

        return ResponseEntity.ok(proyectoService.guardar(proyecto));
    }

    @GetMapping
    public ResponseEntity<List<Proyecto>> listar() {
        return ResponseEntity.ok(proyectoService.listarTodos());
    }
}