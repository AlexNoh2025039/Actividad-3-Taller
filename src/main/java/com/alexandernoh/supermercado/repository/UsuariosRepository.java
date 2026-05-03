package com.alexandernoh.supermercado.repository;

import com.alexandernoh.supermercado.entity.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuariosRepository extends JpaRepository<Usuarios, Integer> {

     Optional<Usuarios> findByUsername(String username);
     Optional<Usuarios> findByEmail(String email);
}