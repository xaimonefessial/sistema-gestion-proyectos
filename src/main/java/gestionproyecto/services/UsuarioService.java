package gestionproyecto.services;

import gestionproyecto.dto.RegistroDto;
import gestionproyecto.entidades.Usuario;
import gestionproyecto.enums.Rol; // Asegúrate de importar tu Enum de Rol correctamente
import gestionproyecto.repositorio.UsuarioRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Usuario registrarUsuario(RegistroDto dto) {
        if (usuarioRepositorio.findByEmail(dto.getEmail()).isPresent()) {
            throw new RuntimeException("El correo ya está registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setApellido(dto.getApellido());
        usuario.setEmail(dto.getEmail());


        usuario.setPassword(passwordEncoder.encode(dto.getPassword()));


        usuario.setRol(Rol.valueOf(dto.getRol().toUpperCase()));

        return usuarioRepositorio.save(usuario);
    }

    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepositorio.findById(id);
    }
}
