package com.alexandernoh.supermercado.repository;

import com.alexandernoh.supermercado.entity.Clientes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientesRepository extends JpaRepository<Clientes, Long> {
}
