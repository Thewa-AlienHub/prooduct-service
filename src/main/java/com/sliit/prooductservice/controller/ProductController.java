package com.sliit.prooductservice.controller;

import com.sliit.prooductservice.entity.Product;
import com.sliit.prooductservice.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // create product
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        product.setId(null); // ensure new insert
        return productRepository.save(product);
    }

    // all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    //  product by id
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //  delete by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (!productRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
