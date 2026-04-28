package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    // ✅ ADD PRODUCT
    @PostMapping("/product")
    public String addProduct(@RequestBody Product product) {
        repo.save(product);
        return "Product Saved: " + product.getName();
    }

    // ✅ GET ALL PRODUCTS
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // ✅ DELETE PRODUCT (NEW)
    @DeleteMapping("/product/{name}")
    public String deleteProduct(@PathVariable String name) {
        repo.deleteById(name);
        return "Deleted: " + name;
    }
}
