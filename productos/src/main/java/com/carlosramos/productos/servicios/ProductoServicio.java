package com.carlosramos.productos.servicios;

import com.carlosramos.productos.modelos.Producto;
import com.carlosramos.productos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServicio {

    @Autowired
    private ProductoRepository repository;

    public List<Producto> listarProductos(){
        return repository.findAll();
    }
}
