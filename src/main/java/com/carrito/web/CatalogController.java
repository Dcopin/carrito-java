package com.carrito.web;

import com.carrito.domain.service.ProductoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class CatalogController {

    private final ProductoService productoService;

    public CatalogController(ProductoService productoService) {
        this.productoService = productoService;
    }
    @GetMapping
    public String index(Model model) {
        model.addAttribute("productos", productoService.listar());
        return "catalogo";
    }
}
