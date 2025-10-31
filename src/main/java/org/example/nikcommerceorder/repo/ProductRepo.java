package org.example.nikcommerceorder.repo;

import jakarta.persistence.Id;
import org.example.nikcommerceorder.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product,Integer> {
}
