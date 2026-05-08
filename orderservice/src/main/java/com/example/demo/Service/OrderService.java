package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Order;
import com.example.demo.Entity.OrderProduct;
import com.example.demo.Repository.OrderProductRepository;
import com.example.demo.Repository.OrderRepository;
import com.example.demo.dto.OrderRequest;
import com.example.demo.dto.OrderResponse;
import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.grpc.InventoryGrpcClient;
import com.example.demo.grpc.PaymentClient;
import com.priyanka.paymentservice.grpc.PaymentResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@Service
public class OrderService {
	
	private OrderRepository repo;
	private OrderProductRepository opRepo;
	
	private PaymentClient paymentClient;
	private static final Logger log = LoggerFactory.getLogger(OrderService.class);
	private OrderProductService opservice;
	
	private final InventoryGrpcClient inventoryClient;
//	
	 public OrderService(OrderRepository repo,OrderProductRepository opRepo,
             OrderProductService opservice, InventoryGrpcClient inventoryClient, PaymentClient paymentClient
            ) {
				this.repo = repo;
				this.opRepo = opRepo;
				this.opservice = opservice;
				this.inventoryClient = inventoryClient;
				this.paymentClient = paymentClient;
				
				}
//	
//	 
	public OrderResponse createOrder(OrderRequest req) {
		System.out.println("DEBUG INSTANCE: " + System.currentTimeMillis());
		log.info("Order service firing");
		List<ProductRequest> prs = req.getProducts();
		boolean available = true;
		for (ProductRequest pr :prs) {
			log.info("Product ID: {}", pr.getProduct());
			if (!inventoryClient.checkStock(pr.getProduct(), pr.getQuantity())) {
				
				available = false;
				break;
			}
		}
		
		 if (!available) {
	            throw new RuntimeException("Out of stock");
	        }
		Order order = new Order();
		
		order.setOrderedBy(req.getOrderedBy());
		order.setOrderedUsername(req.getOrderedUsername());
		order.setStatus("DRAFT");
		order.setTotalAmount(req.getTotalAmount());
		
		Order createdOrder = repo.save(order);
		
		 
		List<ProductResponse> ops = opservice.save(req.getProducts(), createdOrder);
//		
//		for (ProductResponse op: ops) {
//			boolean success = inventoryClient.reduceStock(op.getProduct(), op.getQuantity());
//			
//			if (!success) {
//		        throw new RuntimeException("Failed during stock reduction");
//		    }
//		}
//		
		OrderResponse response = new OrderResponse();
		response.setId(createdOrder.getId());
		response.setOrderedUsername(createdOrder.getOrderedUsername());
		response.setStatus(createdOrder.getStatus());
		response.setTotalAmount(createdOrder.getTotalAmount());
		response.setProducts(ops);
		return response;
	}
	public String confirmOrder(Long id) {
		Order order = repo.findById(id).orElseThrow();
		if (!"DRAFT".equals(order.getStatus())) {
			throw new RuntimeException("invalid status");
		}
		List<OrderProduct> products =  opRepo.findAllByOrderId(id);
		boolean available = true;
		for (OrderProduct pr :products) {
			
			if (!inventoryClient.checkStock(pr.getProduct(), pr.getQuantity())) {
				
				available = false;
				break;
			}
		}
		
		 if (!available) {
	            throw new RuntimeException("Out of stock");
	        }
		
		for (OrderProduct op:products) {
			System.out.println("Before reservStock");
			boolean success = inventoryClient.reserveStock(op.getProduct(), op.getQuantity(), id);
			System.out.println(success);
			if (!success) {
		        throw new RuntimeException("Failed during stock reduction");
		}
		
		
	}
		PaymentResponse response = paymentClient.createPayment(id, order.getTotalAmount());
		order.setStatus("PENDING_PAYMENT");
		repo.save(order);
		return response.getClientSecret();
	}
	

}
