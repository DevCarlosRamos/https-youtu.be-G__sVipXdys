package com.carlosramos.productos.repository;

import com.carlosramos.productos.modelos.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
