package com.example.demo.service;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public List<Producto> listarProductos(String categoria,
                                           Double minPrecio,
                                           Double maxPrecio,
                                           Boolean enStock,
                                           String search,
                                           String ordenarPor,
                                           String direccion) {

        List<Producto> productos = productoRepository.findAll();

        if (categoria != null && !categoria.isBlank()) {
            productos = productos.stream()
                    .filter(p -> p.getCategoria() != null && p.getCategoria().equalsIgnoreCase(categoria))
                    .collect(Collectors.toList());
        }

        if (minPrecio != null) {
            productos = productos.stream()
                    .filter(p -> p.getPrecio() >= minPrecio)
                    .collect(Collectors.toList());
        }

        if (maxPrecio != null) {
            productos = productos.stream()
                    .filter(p -> p.getPrecio() <= maxPrecio)
                    .collect(Collectors.toList());
        }

        if (enStock != null && enStock) {
            productos = productos.stream()
                    .filter(p -> p.getStock() > 0)
                    .collect(Collectors.toList());
        }

        if (search != null && !search.isBlank()) {
            String texto = search.toLowerCase();
            productos = productos.stream()
                    .filter(p -> p.getNombre().toLowerCase().contains(texto)
                            || (p.getDescripcion() != null && p.getDescripcion().toLowerCase().contains(texto)))
                    .collect(Collectors.toList());
        }

        if (ordenarPor != null && !ordenarPor.isBlank()) {
            Comparator<Producto> comparador;

            switch (ordenarPor.toLowerCase()) {
                case "precio":
                    comparador = Comparator.comparing(Producto::getPrecio);
                    break;
                case "stock":
                    comparador = Comparator.comparing(Producto::getStock);
                    break;
                default:
                    comparador = Comparator.comparing(Producto::getNombre, String.CASE_INSENSITIVE_ORDER);
                    break;
            }

            if ("desc".equalsIgnoreCase(direccion)) {
                comparador = comparador.reversed();
            }

            productos = productos.stream().sorted(comparador).collect(Collectors.toList());
        }

        return productos;
    }

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    public Producto crearProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public Producto actualizarProducto(Long id, Producto datosNuevos) {
        Producto producto = buscarPorId(id);
        producto.setNombre(datosNuevos.getNombre());
        producto.setDescripcion(datosNuevos.getDescripcion());
        producto.setPrecio(datosNuevos.getPrecio());
        producto.setStock(datosNuevos.getStock());
        producto.setCategoria(datosNuevos.getCategoria());
        return productoRepository.save(producto);
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }
}
