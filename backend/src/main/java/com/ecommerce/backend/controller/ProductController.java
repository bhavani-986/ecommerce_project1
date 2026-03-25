package com.ecommerce.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.ecommerce.backend.model.Product;
import com.ecommerce.backend.repository.ProductRepository;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductRepository repo;

    // GET all products
    @GetMapping
    public List<Product> getAll() {
        return repo.findAll();
    }

    // ADD product (Admin)
    @PostMapping
    public Product add(@RequestBody Product p) {
        return repo.save(p);
    }

    // DELETE product (Admin)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
    // UPDATE product (Admin)
@PutMapping("/{id}")
public Product update(@PathVariable Long id, @RequestBody Product p) {
    Product existing = repo.findById(id).orElseThrow();

    existing.setName(p.getName());
    existing.setDescription(p.getDescription());
    existing.setPrice(p.getPrice());
    existing.setImageUrl(p.getImageUrl());

    return repo.save(existing);
}
}
