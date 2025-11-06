package org.dias.orderinventory.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.dias.orderinventory.domain.Product;
import org.dias.orderinventory.repo.ProductRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductRepository repo;

    @GetMapping
    public List<Product> list() { return repo.findAll(); }

    @PostMapping
    public Product create(@Valid @RequestBody Product p) { return repo.save(p); }
}