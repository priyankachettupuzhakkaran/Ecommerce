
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
	public boolean reserveStock(long productId, int quantity, long orderId) {
		ReserveStockRequest request = ReserveStockRequest.newBuilder()
				.setProductId(productId)
				.setQuantity(quantity)
				.setOrderId(orderId)
				.build();
		
		ReserveStockResponse response = inventoryStub.reserveStock(request);
		return response.getSuccess();
	}
	public boolean confirmStock(long orderId) {
		ConfirmStockRequest request = ConfirmStockRequest.newBuilder()
				.setOrderId(orderId)
				.build();
		
		ConfirmStockResponse response = inventoryStub.confirmStock(request);
		return response.getSuccess();
	}
	public boolean releaseStock(long orderId) {
		ReleaseStockRequest request = ReleaseStockRequest.newBuilder()
				.setOrderId(orderId)
				.build();
		
		ReleaseStockResponse response = inventoryStub.releaseStock(request);
		return response.getSuccess();
	}

}




