package com.demo.spring.services;

import com.demo.spring.entity.Product;
import com.demo.spring.exception.ProductFoundException;
import com.demo.spring.exception.ProductNotFoundException;
import com.demo.spring.exception.ProductResourceException;
import com.demo.spring.repositories.ProductRepository;
import com.demo.spring.util.ResponseMessage;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return this.productRepository.findAll();
    }

    public Product getOneProduct(Long id) {
        Optional<Product> op = productRepository.findById(id);
        if (op.isPresent()) {
            return op.get();
        } else {
            throw new ProductResourceException("Product with the id " + id + " not found");
        }
    }

    public Product save(Product p) {
        if (p.getPid() != null && productRepository.existsById(p.getPid())) {
            throw new ProductFoundException("Product already exists");
        } else {
            return productRepository.save(p);
        }
    }


    public List<Product> findByCategory(String category) {
        return productRepository.findByCategory(category);
    }

    public List<Product> findByPriceLessThan(Double price) {
        return productRepository.findByPriceLessThan(price);
    }
}