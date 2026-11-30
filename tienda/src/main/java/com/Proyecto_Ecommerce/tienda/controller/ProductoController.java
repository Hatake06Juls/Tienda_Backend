package com.Proyecto_Ecommerce.tienda.controller;

import com.Proyecto_Ecommerce.tienda.model.ProductoModel;
import com.Proyecto_Ecommerce.tienda.repository.CategoriaRepository;
import com.Proyecto_Ecommerce.tienda.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping
    public List<ProductoModel> obtenerTodos() {
        return productoService.listarProductos();
    }

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody ProductoModel producto) {
        // Validación 1: Nombre obligatorio
        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Validación fallida: el nombre del producto es obligatorio."));
        }

        // Validación 2: Precio positivo
        if (producto.getPrecio() == null || producto.getPrecio() <= 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Validación fallida: el precio debe ser mayor a 0."));
        }

        // Validación 3: Categoría existente en MySQL
        if (producto.getCategoria() == null || producto.getCategoria().getId_categoria() == null
                || !categoriaRepository.existsById(producto.getCategoria().getId_categoria())) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Validación fallida: la categoría indicada no existe."));
        }

        ProductoModel creado = productoService.guardarProducto(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody ProductoModel producto) {
        // Verificar si el producto existe antes de actualizar
        if (productoService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "No se encontró el producto con ID: " + id));
        }

        if (producto.getNombre() == null || producto.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Validación fallida: el nombre del producto es obligatorio."));
        }

        if (producto.getPrecio() == null || producto.getPrecio() <= 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Validación fallida: el precio debe ser mayor a 0."));
        }

        ProductoModel actualizado = productoService.actualizarProducto(id, producto);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        if (productoService.buscarPorId(id).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "No se puede eliminar: producto no encontrado con ID: " + id));
        }
        productoService.eliminarProducto(id);
        return ResponseEntity.ok(Map.of("mensaje", "Producto eliminado correctamente."));
    }
}