package com.dev.SimpleWebProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dev.SimpleWebProject.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer>{
	
}
