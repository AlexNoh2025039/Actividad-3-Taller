package com.alexandernoh.supermercado.repository;

import com.alexandernoh.supermercado.entity.Usuarios;
import com.alexandernoh.supermercado.entity.Ventas;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface VentasRepository extends JpaRepository<Ventas, Integer> {
    Optional<Ventas> findByUsuariosAndEstado(Usuarios usuarios, String estado);
}
