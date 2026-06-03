package com.exception.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exception.model.Product;
import com.exception.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class ProductController {
	
	private final ProductService productService;
	
	@PostMapping("/createproduct")
	public ResponseEntity<Product>createProduct(@RequestBody Product product){
		return ResponseEntity.ok(productService.createProduct(product));
	}
	
	  @GetMapping("/getAllProducts")
	    public ResponseEntity<List<Product>> getAllProducts() {
	        return ResponseEntity.ok(productService.getAllProducts());
	    }
	
	@GetMapping("/getproduct/{id}")
	public ResponseEntity<Product> getProduct(@PathVariable Long id){
		return ResponseEntity.ok(productService.getProduct(id));
	}
	
	@PutMapping("/updateproduct{id}")
	public ResponseEntity<Product> updateProduct(@PathVariable Long id,@RequestBody Product product){
		return ResponseEntity.ok(productService.updateProduct(id,product));
	}
	
	@DeleteMapping("/deleteproduct{id}")
	public ResponseEntity<Product> deleteProduct(@PathVariable Long id){
		
		productService.deleteProduct(id);
		return ResponseEntity.ok().build();
	}
		
	}


