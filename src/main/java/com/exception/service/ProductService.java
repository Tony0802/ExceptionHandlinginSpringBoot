package com.exception.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.exception.model.Product;
import com.exception.productexception.DuplicateProductException;
import com.exception.productexception.ProductNotFoundException;
import com.exception.repo.ProductRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	private final ProductRepo productRepo;
	
	public Product createProduct(Product product) {
		
		if(productRepo.findByName(product.getName()).isPresent()) {
			throw new 
			DuplicateProductException
			("Product By The Name" +product.getName()+"Already Present");
		}
		
		return productRepo.save(product);
	}
	
	 public List<Product> getAllProducts() {
	        return productRepo.findAll();
	    }
	
	public Product getProduct(Long id) {
		
		return productRepo.findById(id).orElseThrow(() ->
		new ProductNotFoundException("Product with id" +id+"is Not found"));
	}
	
	public Product updateProduct(Long id,Product product) {
		
		Product existProduct = getProduct(id);
		existProduct.setName(product.getName());
		existProduct.setPrice(product.getPrice());
		return productRepo.save(product);
	}

	public void deleteProduct(Long id) {
		productRepo.deleteById(id);
	}
}
