package com.carlosramos.productos.controlador;

import com.carlosramos.productos.modelos.Producto;
import com.carlosramos.productos.servicios.ProductoServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductoControlador {

    @Autowired
    private ProductoServicio productoServicio;

    @GetMapping("/productos")
    public List<Producto> listarProductos(){
        return productoServicio.listarProductos();
    }
}
