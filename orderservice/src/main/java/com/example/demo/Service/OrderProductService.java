package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Order;
import com.example.demo.Entity.OrderProduct;
import com.example.demo.Repository.OrderProductRepository;
import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
@Service
public class OrderProductService {
	@Autowired
	private OrderProductRepository repo;
	public List<ProductResponse> save(List<ProductRequest> productReqs, Order order) {
		List<OrderProduct> ops = new ArrayList<>();
		for (ProductRequest prodReq : productReqs) {
			OrderProduct op = new OrderProduct();
			op.setOrder(order);
			op.setPrice(prodReq.getPrice());
			op.setProduct(prodReq.getProduct());
			op.setProductName(prodReq.getProductName());
			op.setQuantity(prodReq.getQuantity());
			ops.add(op);	
		}
		List<OrderProduct>products = repo.saveAll(ops);
		List<ProductResponse> prodRes = new ArrayList<>();
		for (OrderProduct op:products) {
			ProductResponse pr = new ProductResponse(op.getId(), op.getProduct(), op.getProductName(), op.getPrice(), op.getQuantity());
			prodRes.add(pr);
		}
		return prodRes;
	}

}
