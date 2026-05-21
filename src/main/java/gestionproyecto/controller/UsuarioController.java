package gestionproyecto.controller;

import gestionproyecto.dto.LoginDto;
import gestionproyecto.dto.RegistroDto;
import gestionproyecto.entidades.Usuario;
import gestionproyecto.repositorio.UsuarioRepositorio;
import gestionproyecto.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/registrar")
    public ResponseEntity<?> registrar(@RequestBody RegistroDto registroDto) {
        try {
            return ResponseEntity.ok(usuarioService.registrarUsuario(registroDto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDto loginDto) {
        try {
            Optional<Usuario> usuarioOpt = usuarioRepositorio.findByEmail(loginDto.getEmail());

            if (usuarioOpt.isEmpty()) {
                return ResponseEntity.status(401).body(Map.of("error", "Credenciales inválidas"));
            }

            Usuario usuario = usuarioOpt.get();

            if (!passwordEncoder.matches(loginDto.getPassword(), usuario.getPassword())) {
                return ResponseEntity.status(401).body(Map.of("error", "Credenciales inválidas"));
            }

            return ResponseEntity.ok(Map.of(
                    "mensaje", "Autenticación exitosa",
                    "email", usuario.getEmail(),
                    "nombre", usuario.getNombre(),
                    "rol", usuario.getRol().name(),
                    "id", usuario.getId()
            ));

        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }
}