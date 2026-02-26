package com.brian.articulos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.brian.articulos.model.Articulo;

public interface ArticuloRepository extends JpaRepository<Articulo, Long> {
}