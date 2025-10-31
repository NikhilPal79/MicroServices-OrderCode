package org.example.nikcommerceorder.service;

import org.example.nikcommerceorder.entity.Product;
import org.example.nikcommerceorder.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepo productRepo;

    public Product addProduct(Product product){
        return productRepo.save(product);
    }

    public Product getById(Integer id){
        return productRepo.findById(id).orElseGet(() -> new Product() );

    }


}

