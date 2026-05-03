package com.alexandernoh.supermercado.service;

import com.alexandernoh.supermercado.entity.DetallesVenta;
import java.util.List;

public interface DetallesVentaService {
    List<DetallesVenta> listar();
    DetallesVenta crear(DetallesVenta detallesVenta);
    DetallesVenta actualizar(DetallesVenta detallesVenta, Integer codigoDetalleVenta);
    DetallesVenta buscarPorId(Integer codigoDetalleVenta);
    void eliminar(Integer codigoDetalleVenta);
}
