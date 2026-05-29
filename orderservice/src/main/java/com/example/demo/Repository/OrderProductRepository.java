package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.OrderProduct;
@Repository
public interface OrderProductRepository extends JpaRepository<OrderProduct, Long> {

	List<OrderProduct> findAllByOrderId(long id);

}
