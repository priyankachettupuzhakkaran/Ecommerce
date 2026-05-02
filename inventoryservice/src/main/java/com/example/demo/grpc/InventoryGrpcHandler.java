package com.example.demo.grpc;
import com.example.grpc.*; 
import com.example.demo.Service.ProductService;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
@GrpcService
public class InventoryGrpcHandler extends InventoryServiceGrpc.InventoryServiceImplBase {
	private ProductService service;
	public InventoryGrpcHandler(ProductService service) {
		this.service = service;
	}
	@Override 
	public void checkStock(CheckStockRequest request, StreamObserver<CheckStockResponse> responseObserver) {
		System.out.println("Reaching the server check");
		boolean available = service.checkStock(request.getProductId(), request.getQuantity());
		CheckStockResponse response = CheckStockResponse.newBuilder().setAvailable(available).build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
	@Override
	public void reduceStock(ReduceStockRequest request, StreamObserver<ReduceStockResponse> responseObserver) {
		System.out.println("Reaching the server reduce");
		boolean success = service.reduceStock(request.getProductId(), request.getQuantity());
		ReduceStockResponse response= ReduceStockResponse.newBuilder().setSuccess(success).build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}

}

