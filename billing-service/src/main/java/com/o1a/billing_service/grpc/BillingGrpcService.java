package com.o1a.billing_service.grpc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.o1a.billing.BillingRequest;
import com.o1a.billing.BillingResponse;
import com.o1a.billing.BillingServiceGrpc.BillingServiceImplBase;

import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class BillingGrpcService extends BillingServiceImplBase {

    static final Logger log = LoggerFactory.getLogger(BillingGrpcService.class); 

    @Override
    public void createBillingAccount(BillingRequest request, StreamObserver<BillingResponse> responseObserver) {
        log.warn("create Billing account request received {}", request.toString());

        BillingResponse response = BillingResponse.newBuilder()
            .setAccountId("123456")
            .setStatus("ACTIVE")
            .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
