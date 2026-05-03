package com.alexandernoh.supermercado.repository;

import com.alexandernoh.supermercado.entity.Productos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductosRepository extends JpaRepository<Productos, Integer> {
}
