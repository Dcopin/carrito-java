package com.carrito.domain.model;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CartItemTest {

    private CartItem item;

    @Before
    public void setUp() {
        item = new CartItem(1, "Cámara", 1500.0, 2);
    }

    @Test
    public void testGetSubtotal() {
        assertEquals(Double.valueOf(3000.0), item.getSubtotal());
    }
}
