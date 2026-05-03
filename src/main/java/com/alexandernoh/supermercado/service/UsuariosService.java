package com.alexandernoh.supermercado.service;

import com.alexandernoh.supermercado.entity.Usuarios;

import java.util.List;

public interface UsuariosService {
    List<Usuarios> listar();
    Usuarios crear(Usuarios usuarios);
    Usuarios actualizar(Usuarios usuarios, Integer codigoUsuario);
    Usuarios buscarPorId(Integer codigoUsuario);
    void eliminar(Integer codigoUsuario);

    Usuarios registrar(Usuarios usuario);
}