package com.example.demo.service;

import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class ProductoServiceTest {

    @Test
    void listarProductosDevuelveTodosLosProductos() {
        ProductoRepository repository = mock(ProductoRepository.class);

        Producto p1 = new Producto();
        p1.setNombre("Teclado");
        p1.setCategoria("gaming");
        p1.setPrecio(50);
        p1.setStock(5);

        Producto p2 = new Producto();
        p2.setNombre("Mesa");
        p2.setCategoria("muebles");
        p2.setPrecio(100);
        p2.setStock(2);

        when(repository.findAll()).thenReturn(List.of(p1, p2));

        ProductoService service = new ProductoService(repository);

        List<Producto> resultado = service.listarProductos();

        assertEquals(2, resultado.size());
    }

    @Test
    void filtrarProductosPorCategoria() {
        ProductoRepository repository = mock(ProductoRepository.class);

        Producto p1 = new Producto();
        p1.setNombre("Teclado");
        p1.setCategoria("gaming");
        p1.setPrecio(50);
        p1.setStock(5);

        Producto p2 = new Producto();
        p2.setNombre("Mesa");
        p2.setCategoria("muebles");
        p2.setPrecio(100);
        p2.setStock(2);

        when(repository.findAll()).thenReturn(List.of(p1, p2));

        ProductoService service = new ProductoService(repository);

        List<Producto> resultado = service.listarProductos(
                "gaming", null, null, null, null, null, null
        );

        assertEquals(1, resultado.size());
        assertEquals("Teclado", resultado.get(0).getNombre());
    }

    @Test
    void filtrarProductosPorPrecioMinimo() {
        ProductoRepository repository = mock(ProductoRepository.class);

        Producto p1 = new Producto();
        p1.setNombre("Teclado");
        p1.setPrecio(50);
        p1.setStock(5);

        Producto p2 = new Producto();
        p2.setNombre("Ordenador");
        p2.setPrecio(800);
        p2.setStock(3);

        when(repository.findAll()).thenReturn(List.of(p1, p2));

        ProductoService service = new ProductoService(repository);

        List<Producto> resultado = service.listarProductos(
                null, 100.0, null, null, null, null, null
        );

        assertEquals(1, resultado.size());
        assertEquals("Ordenador", resultado.get(0).getNombre());
    }
}