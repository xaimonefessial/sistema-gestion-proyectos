package gestionproyecto.services;


import gestionproyecto.entidades.Proyecto;
import gestionproyecto.repositorio.ProyectoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProyectoService {

    @Autowired
    private ProyectoRepositorio proyectoRepositorio;

    public List<Proyecto> listarTodos() {
        return proyectoRepositorio.findAll();
    }

    public Optional<Proyecto> buscarPorId(Long id) {
        return proyectoRepositorio.findById(id);
    }

    public Proyecto guardar(Proyecto proyecto) {
        return proyectoRepositorio.save(proyecto);
    }

    public void eliminar(Long id) {
        proyectoRepositorio.deleteById(id);
    }
}