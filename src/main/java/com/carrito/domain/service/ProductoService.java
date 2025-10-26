package com.carrito.domain.service;

import com.carrito.domain.model.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    List<Producto> listar();
    Optional<Producto> porId(Integer id);
}
