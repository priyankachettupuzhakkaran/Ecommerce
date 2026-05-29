package com.example.demo.grpc;
import com.example.demo.Service.ProductService;
import com.example.grpc.CheckStockRequest;
import com.example.grpc.CheckStockResponse;
import com.example.grpc.ConfirmStockRequest;
import com.example.grpc.ConfirmStockResponse;
import com.example.grpc.InventoryServiceGrpc;
import com.example.grpc.ReleaseStockRequest;
import com.example.grpc.ReleaseStockResponse;
import com.example.grpc.ReserveStockRequest;
import com.example.grpc.ReserveStockResponse;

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
		
		boolean available = service.checkStock(request.getProductId(), request.getQuantity());
		CheckStockResponse response = CheckStockResponse.newBuilder().setAvailable(available).build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
	@Override
	public void reserveStock(ReserveStockRequest request, StreamObserver<ReserveStockResponse> responseObserver) {
		System.out.println("Reaching the server reduce");
		boolean success = service.reserveStock(request.getProductId(), request.getQuantity(), request.getOrderId());
		ReserveStockResponse response= ReserveStockResponse.newBuilder().setSuccess(success).build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
	public void confirmStock(ConfirmStockRequest request, StreamObserver<ConfirmStockResponse> responseObserver) {
		boolean success = service.confirmStock(request.getOrderId());
		ConfirmStockResponse response = ConfirmStockResponse.newBuilder().setSuccess(success).build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
	public void releaseStock(ReleaseStockRequest request, StreamObserver<ReleaseStockResponse> responseObserver) {
		boolean success = service.releaseStock(request.getOrderId());
		ReleaseStockResponse response = ReleaseStockResponse.newBuilder().setSuccess(success).build();
		responseObserver.onNext(response);
		responseObserver.onCompleted();
	}
	

}

