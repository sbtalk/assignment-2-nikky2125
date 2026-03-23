package com.demo.spring.controllers;

import com.demo.spring.entity.Product;
import com.demo.spring.services.ProductService;
import com.demo.spring.util.ResponseMessage;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")

public class ProductRestController {

    private final ProductService productService;

    public ProductRestController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> findAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Product> getOneProduct(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getOneProduct(id));
    }


    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Product> storeProduct(@RequestBody Product p) {
        return ResponseEntity.ok(productService.save(p));
    }



    @GetMapping(path = "/category/{category}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> findByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productService.findByCategory(category));
    }


    @GetMapping(path = "/cheaper-than/{price}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Product>> findCheaperThan(@PathVariable Double price) {
        return ResponseEntity.ok(productService.findByPriceLessThan(price));
    }
}