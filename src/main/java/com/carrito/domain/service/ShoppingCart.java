package com.carrito.domain.service;

import com.carrito.domain.model.CartItem;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private final List<CartItem> items = new ArrayList<>();

    public List<CartItem> getItems() { return items; }

    public void add(CartItem nuevo) {
        // si ya existe, suma cantidades
        for (CartItem it : items) {
            if (it.getProductoId().equals(nuevo.getProductoId())) {
                it.setCantidad(it.getCantidad() + nuevo.getCantidad());
                return;
            }
        }
        items.add(nuevo);
    }

    public void remove(Integer productoId) {
        items.removeIf(i -> i.getProductoId().equals(productoId));
    }

    public void clear() { items.clear(); }

    public double getTotal() {
        return items.stream().mapToDouble(CartItem::getSubtotal).sum();
    }

    public boolean isEmpty() { return items.isEmpty(); }
}
