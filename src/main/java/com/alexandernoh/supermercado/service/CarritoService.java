package com.alexandernoh.supermercado.service;

public interface CarritoService {
    void agregarProducto(Integer idProducto, String username);
    void quitarProducto(Integer idDetalle);
    void finalizarCompra(Integer idVenta);
}