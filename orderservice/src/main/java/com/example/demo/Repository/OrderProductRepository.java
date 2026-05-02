package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.OrderProduct;
@Repository
public interface OrderProductRepository extends JpaRepository<OrderProduct, Long> {

}
