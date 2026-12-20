package com.dev.SimpleWebProject.service;

//import java.util.ArrayList;
//import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dev.SimpleWebProject.model.Product;
import com.dev.SimpleWebProject.repository.ProductRepo;

@Service
public class ProductService {
	
	@Autowired
	ProductRepo repo;

//	List<Product> products = new ArrayList<>(Arrays.asList(new Product(101, "Iphone", 50000),
//			new Product(102, "Canon Camera", 70000), new Product(103, "Shure Mic", 10000)));

	public List<Product> getProducts() {
//		return products;
		return repo.findAll();
	}

	public Product getProductId(int prodId) {
//		return products.stream().filter(p -> p.getProdId() == prodId).findFirst()
//				.orElse(new Product(100, "No Item", 0.0));
		return repo.findById(prodId).orElse(new Product(100, "No Item", 0.0));
	}

	public void addProduct(Product p) {
//		products.add(p);
		repo.save(p);
	}

	public void updateProduct(Product prod) {
//		int index = 0;
//		for (int i = 0; i < products.size(); i++) {
//			if (products.get(i).getProdId() == prod.getProdId()) {
//				index = i;
//				break;
//			}
//		}
//		products.set(index, prod);
		repo.save(prod);
	}

	public void deleteProduct(int prodId) {
//1.		products.removeIf(p -> p.getProdId() == prodId);
		
//2.		int index = 0;
//		for (int i = 0; i < products.size(); i++) {
//			if (products.get(i).getProdId() == prodId) {
//				index = i;
//				break;
//			}
//		}
//		products.remove(index);
		
		repo.deleteById(prodId);
	}
}
