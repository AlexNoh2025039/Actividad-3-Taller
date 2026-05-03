package com.alexandernoh.supermercado.service;

import com.alexandernoh.supermercado.entity.Productos;
import com.alexandernoh.supermercado.exception.ResourceNotFoundException;
import com.alexandernoh.supermercado.repository.ProductosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
class ProductosServiceImpl implements ProductosService {

    private final ProductosRepository productosRepository;

    public ProductosServiceImpl(ProductosRepository productosRepository) {
        this.productosRepository = productosRepository;
    }

    @Override
    public List<Productos> listar() {
        return productosRepository.findAll();
    }

    @Override
    public Productos crear(Productos productos) {

        // AQUÍ SE DEJA NULL EL ID PARA QUE MYSQL LO GENERE AUTOMÁTICAMENTE
        productos.setCodigoProducto(null);

        return productosRepository.save(productos);
    }

    @Override
    public Productos buscarPorId(Integer codigoProducto) {
        return productosRepository.findById(codigoProducto)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producto no encontrado con código: " + codigoProducto));
    }

    @Override
    public Productos actualizar(Productos productos, Integer codigoProducto) {
        Productos existe = buscarPorId(codigoProducto);

        existe.setNombreProducto(productos.getNombreProducto());
        existe.setPrecio(productos.getPrecio());
        existe.setStock(productos.getStock());
        existe.setEstado(productos.getEstado());
        return productosRepository.save(existe);
    }

    @Override
    public void eliminar(Integer codigoProducto) {

        if (!productosRepository.existsById(codigoProducto)) {
            throw new ResourceNotFoundException("Producto no encontrado con código: " + codigoProducto);
        }

        productosRepository.deleteById(codigoProducto);
    }
}