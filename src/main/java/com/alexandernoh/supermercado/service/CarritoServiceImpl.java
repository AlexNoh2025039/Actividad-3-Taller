package com.alexandernoh.supermercado.service;

import com.alexandernoh.supermercado.entity.*;
import com.alexandernoh.supermercado.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class CarritoServiceImpl implements CarritoService {

    private final ProductosRepository productosRepository;
    private final VentasRepository ventasRepository;
    private final DetallesVentaRepository detallesRepository;
    private final UsuariosRepository usuariosRepository;

    public CarritoServiceImpl(ProductosRepository productosRepository,
                              VentasRepository ventasRepository,
                              DetallesVentaRepository detallesRepository,
                              UsuariosRepository usuariosRepository) {
        this.productosRepository = productosRepository;
        this.ventasRepository = ventasRepository;
        this.detallesRepository = detallesRepository;
        this.usuariosRepository = usuariosRepository;
    }

    @Override
    public void agregarProducto(Integer idProducto, String email) {

        System.out.println("LOGIN RECIBIDO (EMAIL): " + email);

        Productos producto = productosRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // 🔥 OBTENER USUARIO REAL DESDE SPRING SECURITY (NO DEPENDER DEL PARAMETRO)
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userEmail = auth.getName();

        Usuarios usuario = usuariosRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Ventas venta = ventasRepository.findByUsuariosAndEstado(usuario, "CARRITO")
                .orElseGet(() -> {
                    Ventas v = new Ventas();
                    v.setUsuarios(usuario);
                    v.setEstado("CARRITO");
                    v.setFechaVenta(LocalDate.now());
                    v.setTotal(0.0);
                    v.setClientes(null);
                    return ventasRepository.save(v);
                });

        DetallesVenta detalle = new DetallesVenta();
        detalle.setProductos(producto);
        detalle.setVentas(venta);
        detalle.setCantidad(1);
        detalle.setPrecioUnitario(producto.getPrecio());
        detalle.setSubtotal(producto.getPrecio());

        detallesRepository.save(detalle);
    }

    @Override
    public void quitarProducto(Integer idDetalle) {
        detallesRepository.deleteById(idDetalle);
    }

    @Override
    public void finalizarCompra(Integer idVenta) {

        Ventas venta = ventasRepository.findById(idVenta)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        venta.setEstado("FINALIZADA");
        venta.setFechaVenta(LocalDate.now());

        ventasRepository.save(venta);
    }
}