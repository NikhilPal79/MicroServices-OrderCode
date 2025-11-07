package org.example.nikcommerceorder.controller;

import org.example.nikcommerceorder.entity.Product;
import org.example.nikcommerceorder.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/order/product")
public class ProductController {

    @Autowired
    private ProductService productService;


    @PostMapping()
    public Product addProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }


    @GetMapping("/{id}")
    public Product getProduct(@PathVariable("id") Integer productid){
        return productService.getById(productid);
    }
}
