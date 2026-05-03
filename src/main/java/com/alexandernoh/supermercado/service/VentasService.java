package com.alexandernoh.supermercado.service;

import com.alexandernoh.supermercado.entity.Ventas;

import java.util.List;

public interface VentasService {
    List<Ventas> listar();
    Ventas crear(Ventas ventas);
    Ventas actualizar(Ventas ventas, Integer codigoVenta);
    Ventas buscarPorId(Integer codigoVenta);
    void eliminar(Integer codigoVenta);
}
