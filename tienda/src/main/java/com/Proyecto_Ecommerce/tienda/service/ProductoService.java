package com.Proyecto_Ecommerce.tienda.service;

import com.Proyecto_Ecommerce.tienda.model.ProductoModel;
import com.Proyecto_Ecommerce.tienda.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<ProductoModel> listarProductos() {
        return productoRepository.findAll();
    }

    public Optional<ProductoModel> buscarPorId(Integer id) {
        return productoRepository.findById(id);
    }

    public ProductoModel guardarProducto(ProductoModel producto) {
        return productoRepository.save(producto);
    }

    public ProductoModel actualizarProducto(Integer id, ProductoModel datos) {
        ProductoModel existente = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + id));

        existente.setNombre(datos.getNombre());
        existente.setPrecio(datos.getPrecio());
        existente.setColor(datos.getColor());
        existente.setTallas(datos.getTallas());
        existente.setTallasDisp(datos.getTallasDisp());
        existente.setSku(datos.getSku());
        existente.setFit(datos.getFit());
        existente.setGsm(datos.getGsm());
        existente.setBadge(datos.getBadge());
        existente.setBadgeClass(datos.getBadgeClass());
        existente.setImg(datos.getImg());
        existente.setAlt(datos.getAlt());

        if (datos.getCategoria() != null) {
            existente.setCategoria(datos.getCategoria());
        }

        return productoRepository.save(existente);
    }

    public void eliminarProducto(Integer id) {
        productoRepository.deleteById(id);
    }
}