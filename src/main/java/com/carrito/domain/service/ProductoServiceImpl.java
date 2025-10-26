package com.carrito.domain.service;

import com.carrito.domain.model.Producto;
import com.carrito.domain.service.ProductoService;
import com.carrito.infra.db.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;

    public ProductoServiceImpl(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Producto> listar() {
        return repo.findAll();
    }

    @Override
    public Optional<Producto> porId(Integer id) {
        return repo.findById(id);
    }
}

