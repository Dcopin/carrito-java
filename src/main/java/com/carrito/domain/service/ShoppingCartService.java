package com.carrito.domain.service;

import com.carrito.domain.model.CartItem;

import java.util.List;

public interface ShoppingCartService {
    List<CartItem> getItems();
    double getTotal();

    void agregarProducto(Integer productoId, int cantidad);
    void eliminarProducto(Integer productoId);
    void limpiar();
}
