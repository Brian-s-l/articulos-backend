package com.brian.articulos.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import com.brian.articulos.model.Articulo;
import com.brian.articulos.repository.ArticuloRepository;

@Service
public class ArticuloService {

    @Autowired
    private ArticuloRepository articuloRepository;

    // Listar todos
    public List<Articulo> listarTodos() {
        return articuloRepository.findAll();
    }

    // Guardar con validación
    public Articulo guardar(Articulo articulo) {

        if (articulo.getNombre() == null || articulo.getNombre().isEmpty()) {
            throw new RuntimeException("El nombre es obligatorio");
        }

        if (articulo.getPrecio() == null || articulo.getPrecio() <= 0) {
            throw new RuntimeException("El precio debe ser mayor a 0");
        }

        return articuloRepository.save(articulo);
    }
}