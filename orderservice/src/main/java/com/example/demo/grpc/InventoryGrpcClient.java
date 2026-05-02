
package com.example.demo.grpc;

import org.springframework.stereotype.Service;
import net.devh.boot.grpc.client.inject.GrpcClient;
import com.example.grpc.*;

@Service
public class InventoryGrpcClient {
	@GrpcClient("inventory-service")
	private InventoryServiceGrpc.InventoryServiceBlockingStub inventoryStub;
	public boolean checkStock(long productId, int quantity) {
		CheckStockRequest request = CheckStockRequest.newBuilder()
				.setProductId(productId)
				.setQuantity(quantity)
				.build();
		System.out.println("reaching grpc client checkstock");
		CheckStockResponse response = inventoryStub.checkStock(request);
		return response.getAvailable();
	}
	public boolean reduceStock(long productId, int quantity) {
		ReduceStockRequest request = ReduceStockRequest.newBuilder()
				.setProductId(productId)
				.setQuantity(quantity)
				.build();
		System.out.println("Reaching Grpc client reduceStock");
		ReduceStockResponse response = inventoryStub.reduceStock(request);
		return response.getSuccess();
	}
	

}




