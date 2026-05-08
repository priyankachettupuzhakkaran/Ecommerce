package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Category;
import com.example.demo.Entity.Product;
import com.example.demo.Entity.ProductReservation;
import com.example.demo.Repository.CategoryRepository;
import com.example.demo.Repository.ProductRepository;
import com.example.demo.Repository.ReservationRepo;
import com.example.demo.SecurityConfig.SecurityConfig;
import com.example.demo.dto.Productdto;

@Service
public class ProductService {

   
	@Autowired
	public ProductRepository repo;
	@Autowired 
	private CategoryRepository categoryRepo;
	@Autowired
	private ReservationRepo reservationRepo;

   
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
	public boolean reserveStock(long productId, int quantity, long orderId) {
		
		Product product = repo.findById(productId).orElseThrow();
		
		if (product.getStockQuantity()<= quantity) {
			return false;
		}
		else {
			ProductReservation reservation = new ProductReservation();
			
			product.setStockQuantity(product.getStockQuantity()-quantity);
			repo.save(product);
			reservation.setProduct(product);
			reservation.setOrderId(orderId);
			reservation.setQuantity(quantity);
			reservation.setStatus("RESERVED");
			reservationRepo.save(reservation);
			
			return true;
		}
	}
	public boolean confirmStock(long orderId) {
		List<ProductReservation> reservations = reservationRepo.findAllByOrderId(orderId);
		if(!reservations.isEmpty()) {
			for(ProductReservation reservation: reservations) {
				reservation.setStatus("CONFIRMED");
			}
		}
		return true;
	}
	public boolean releaseStock(long orderId) {
		List<ProductReservation> reservations = reservationRepo.findAllByOrderId(orderId);
		List<Product> products = new ArrayList<>(); 
		
		if (!reservations.isEmpty()) {
			for (ProductReservation reservation: reservations) {
				reservation.setStatus("RELEASED");
				Product product = reservation.getProduct();
				product.setStockQuantity(product.getStockQuantity() + reservation.getQuantity());
				products.add(product);
			}
		}
		reservationRepo.saveAll(reservations);
		repo.saveAll(products);
		return true;
	}


}
