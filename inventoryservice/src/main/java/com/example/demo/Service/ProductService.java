package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Category;
import com.example.demo.Entity.Product;
import com.example.demo.Repository.CategoryRepository;
import com.example.demo.Repository.ProductRepository;
import com.example.demo.dto.Productdto;
@Service
public class ProductService {
	@Autowired
	public ProductRepository repo;
	@Autowired 
	private CategoryRepository categoryRepo;
	public Product addProduct(Productdto productdto) {
		Product product = new Product();
		product.setName(productdto.getName());
		product.setDescription(productdto.getDescription());
		long categoryId = productdto.getCategory();
		Category category = categoryRepo.findById(categoryId).orElseThrow();
		product.setCategory(category);
		product.setPrice(productdto.getPrice());
		product.setStockQuantity(productdto.getStockQuantity());
		return repo.save(product);
	}
	public boolean checkStock(long productId, int quantity) {
		System.out.println("is firing");
		Product product = repo.findById(productId).orElseThrow();
		return product.getStockQuantity()>=quantity; 
	}
	public boolean reduceStock(long productId, int quantity) {
		System.out.println("being fired");
		Product product = repo.findById(productId).orElseThrow();
		System.out.println(product.getStockQuantity());
		System.out.println(quantity);
		if (product.getStockQuantity()<= quantity) {
			return false;
		}
		else {
			
			product.setStockQuantity(product.getStockQuantity()-quantity);
			repo.save(product);
			return true;
		}
	}


}
