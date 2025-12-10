package com.redis.redisApp.dao;

import com.redis.redisApp.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.repository.configuration.EnableRedisRepositories;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Repository
@EnableRedisRepositories
public class ProductRepository {

    public static final String PRODUCT_HASH = "PRODUCT_HASH";

    @Autowired
    RedisTemplate redisTemplate;

    public List<Product> findAllProduct() {
        return redisTemplate.opsForHash().values(PRODUCT_HASH);
    }

    public Product findProductById(int id) {
        return (Product) redisTemplate.opsForHash().get(PRODUCT_HASH, id);
    }

    public Product saveProduct(@RequestBody Product product) {
        redisTemplate.opsForHash().put(PRODUCT_HASH,product.getId(), product);
        return product;
    }

    public Long deleteProductById(int id) {
        return redisTemplate.opsForHash().delete(PRODUCT_HASH, id);
    }
}
