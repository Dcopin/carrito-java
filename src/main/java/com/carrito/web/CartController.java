package com.carrito.web;

import com.carrito.domain.service.ShoppingCartService;
import jakarta.validation.constraints.Positive;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/carrito")
public class CartController {

    private final ShoppingCartService cart;

    public CartController(ShoppingCartService cart) {
        this.cart = cart;
    }

    // GET /carrito  -> vista carrito
    @GetMapping
    public String ver(Model model) {
        model.addAttribute("items", cart.getItems());
        model.addAttribute("total", cart.getTotal());
        return "carrito"; // templates/carrito.html
    }

    // POST /carrito/agregar
    @PostMapping("/agregar")
    public String agregar(@RequestParam Integer productoId,
                          @RequestParam(defaultValue = "1") @Positive Integer cantidad) {
        cart.agregarProducto(productoId, cantidad);
        return "redirect:/"; // vuelve al catálogo
    }

    // POST /carrito/eliminar
    @PostMapping("/eliminar")
    public String eliminar(@RequestParam Integer productoId) {
        cart.eliminarProducto(productoId);
        return "redirect:/carrito";
    }

    // POST /carrito/limpiar
    @PostMapping("/limpiar")
    public String limpiar() {
        cart.limpiar();
        return "redirect:/carrito";
    }
}
