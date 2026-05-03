package com.alexandernoh.supermercado.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "ventas")
public class Ventas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_venta")
    private Integer codigoVenta;

    @NotNull(message = "La fecha no puede estar vacia")
    @Column(name = "fecha_venta")
    private LocalDate fechaVenta;

    @DecimalMin(value = "0.0", message = "El total no puede ser negativo")
    @Column(name = "total")
    private Double total;

    @Column(name = "estado", nullable = false)
    private String estado;

    @ManyToOne
    @JoinColumn(name = "clientes_dpi_cliente", referencedColumnName = "dpi_cliente", foreignKey = @ForeignKey(name = "fk_ventas_clientes"))
     private Clientes clientes;

    @ManyToOne
    @JoinColumn(name = "usuarios_codigo_usuario", referencedColumnName = "codigo_usuario", foreignKey = @ForeignKey(name = "fk_ventas_usuarios"))
    @NotNull(message = "El codigo del usuario no puede estar vacio")
    private Usuarios usuarios;
}