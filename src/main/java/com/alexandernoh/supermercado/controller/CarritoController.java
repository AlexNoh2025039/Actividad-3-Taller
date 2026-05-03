package com.alexandernoh.supermercado.controller;

import com.alexandernoh.supermercado.entity.Usuarios;
import com.alexandernoh.supermercado.entity.Ventas;
import com.alexandernoh.supermercado.repository.DetallesVentaRepository;
import com.alexandernoh.supermercado.repository.UsuariosRepository;
import com.alexandernoh.supermercado.repository.VentasRepository;
import com.alexandernoh.supermercado.service.CarritoService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    private final CarritoService carritoService;
    private final UsuariosRepository usuariosRepository;
    private final VentasRepository ventasRepository;
    private final DetallesVentaRepository detallesRepository;

    public CarritoController(CarritoService carritoService,
                             UsuariosRepository usuariosRepository,
                             VentasRepository ventasRepository,
                             DetallesVentaRepository detallesRepository) {
        this.carritoService = carritoService;
        this.usuariosRepository = usuariosRepository;
        this.ventasRepository = ventasRepository;
        this.detallesRepository = detallesRepository;
    }

    @GetMapping("/agregar/{id}")
    public String agregar(@PathVariable Integer id, Authentication auth) {
        String email = auth.getName();
        carritoService.agregarProducto(id, email);
        return "redirect:/carrito/ver";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        carritoService.quitarProducto(id);
        return "redirect:/carrito/ver";
    }

    @GetMapping("/finalizar/{id}")
    public String finalizar(@PathVariable Integer id) {
        carritoService.finalizarCompra(id);
        return "redirect:/ventas";
    }

    @GetMapping("/ver")
    public String verCarrito(Model model, Authentication auth) {

         String email = auth.getName();

         Usuarios usuario = usuariosRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

         Ventas venta = ventasRepository.findByUsuariosAndEstado(usuario, "CARRITO")
                .orElse(null);

        if (venta == null) {
            model.addAttribute("detalles", List.of());
            model.addAttribute("ventaId", null);
            return "carrito";
        }

        // ✔ Detalles de la venta
        model.addAttribute("detalles",
                detallesRepository.findAll()
                        .stream()
                        .filter(d -> d.getVentas().getCodigoVenta().equals(venta.getCodigoVenta()))
                        .toList()
        );

        model.addAttribute("ventaId", venta.getCodigoVenta());

        return "carrito";
    }
}