package com.exception.repo;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exception.model.Product;

public interface ProductRepo extends JpaRepository<Product, Long>{

	//Using fields 
	Optional<Product> findByName(String name);
	
	
	//List<Product> findByPrice(Double price);
	
	//combining fields 
	//List<Product>findByNameAndPrice(String name,Double price);
	
	//using operator
	//List<Product> findByPriceGreaterThan(Double price);
	
	
	
}
