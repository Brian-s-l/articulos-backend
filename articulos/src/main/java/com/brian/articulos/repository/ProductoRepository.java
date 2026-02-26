package com.brian.articulos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.brian.articulos.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}