package com.redis.redisApp.controller;

import com.redis.redisApp.dao.ProductRepository;
import com.redis.redisApp.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@EnableCaching
public class ProductController {

    @Autowired
    ProductRepository repo;

    @GetMapping
    public List<Product> findAllProduct() {
        return repo.findAllProduct();
    }

    @GetMapping("/{id}")
    @Cacheable(key = "#id", value = "PRODUCT", unless = "#result.amount < 1000")
    public Product findProductById(@PathVariable int id) {
        System.out.println("get from DB");
        return repo.findProductById(id);
    }

    @PostMapping
    public String saveProduct(@RequestBody Product product) {
        repo.saveProduct(product);
        return "Product " + product.getName() + " saved successfully !";
    }

    @PutMapping
    @CachePut(key = "#product.id", value = "PRODUCT")
    public Product updateProduct(@RequestBody Product product) {
        System.out.println("Updated to DB");
        return repo.updateProduct(product);
    }

    @DeleteMapping("/{id}")
    @CacheEvict(value = "PRODUCT", key = "#id")
    public String deleteProductById(@PathVariable int id) {
        Long productId = repo.deleteProductById(id);
        return "Product ID " + productId + " Deleted successfully";
    }
}
