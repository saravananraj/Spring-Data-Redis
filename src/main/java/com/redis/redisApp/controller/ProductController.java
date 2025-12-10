package com.redis.redisApp.controller;

import com.redis.redisApp.dao.ProductRepository;
import com.redis.redisApp.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductRepository repo;

    @GetMapping
    public List<Product> findAllProduct() {
        return repo.findAllProduct();
    }

    @GetMapping("/{id}")
    public Product findProductById(@PathVariable int id) {
        return repo.findProductById(id);
    }

    @PostMapping
    public String saveProduct(@RequestBody Product product) {
        repo.saveProduct(product);
        return "Product " + product.getName() + " saved successfully !";
    }

    @DeleteMapping("/{id}")
    public String deleteProductById(@PathVariable int id) {
        Long productId = repo.deleteProductById(id);
        return "Product " + productId + " deleted successfully";
    }
}
