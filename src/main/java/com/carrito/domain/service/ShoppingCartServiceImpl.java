package com.carrito.domain.service;

import com.carrito.domain.model.CartItem;
import com.carrito.domain.model.Producto;
import com.carrito.domain.service.ProductoService;
import com.carrito.domain.service.ShoppingCart;
import com.carrito.domain.service.ShoppingCartService;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.List;

@Service
@SessionScope // un carrito por sesión del navegador
public class ShoppingCartServiceImpl implements ShoppingCartService {

    private final ProductoService productoService;
    private final ShoppingCart cart = new ShoppingCart();

    public ShoppingCartServiceImpl(ProductoService productoService) {
        this.productoService = productoService;
    }

    @Override
    public List<CartItem> getItems() { return cart.getItems(); }

    @Override
    public double getTotal() { return cart.getTotal(); }

    @Override
    public void agregarProducto(Integer productoId, int cantidad) {
        Producto p = productoService.porId(productoId)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productoId));

        if (cantidad < 1) cantidad = 1;
        if (p.getStock() != null && cantidad > p.getStock()) {
            cantidad = p.getStock();
        }

        cart.add(new CartItem(p.getId(), p.getNombre(), p.getPrecio(), cantidad));
    }

    @Override
    public void eliminarProducto(Integer productoId) { cart.remove(productoId); }

    @Override
    public void limpiar() { cart.clear(); }
}

