package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Product;
import com.example.demo.Service.ProductService;
import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.Productdto;

@RestController
@RequestMapping("/inventory")
public class ProductController {
	@Autowired
	private ProductService service;
	
	@PostMapping("/products")
	public ResponseEntity<ApiResponse<Product>> createProduct(@RequestBody Productdto product) {
		System.out.println("reached productController");
		Product newProd = service.addProduct(product);
		
			return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<Product>("productCreated", newProd)) ;
	
		
	}
	
	

}
