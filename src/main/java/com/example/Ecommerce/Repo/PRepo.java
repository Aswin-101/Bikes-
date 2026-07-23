package com.example.Ecommerce.Repo;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Ecommerce.Model.Product;

@Repository
public interface PRepo extends JpaRepository<Product, Long> {
    Product findByName(String name);
	
	Product findByBrand(String brand);
	
	Product findByCategory(String Category);
	
	Optional<Product>findById(Long id);
}