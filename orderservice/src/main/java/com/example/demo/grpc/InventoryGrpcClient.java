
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
		
		CheckStockResponse response = inventoryStub.checkStock(request);
		return response.getAvailable();
	}
	public boolean reduceStock(long productId, int quantity) {
		ReduceStockRequest request = ReduceStockRequest.newBuilder()
				.setProductId(productId)
				.setQuantity(quantity)
				.build();
		
		ReduceStockResponse response = inventoryStub.reduceStock(request);
		return response.getSuccess();
	}
	

}




