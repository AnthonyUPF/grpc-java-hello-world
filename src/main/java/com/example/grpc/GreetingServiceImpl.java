package com.example.grpc;

import io.grpc.stub.StreamObserver;

public class GreetingServiceImpl
    extends GreetingServiceGrpc.GreetingServiceImplBase {

    @Override
    public void greeting(
            GreetingServiceOuterClass.HelloRequest request,
            StreamObserver<GreetingServiceOuterClass.HelloResponse> responseObserver) {

        String name = request.getName();

        for (int i = 1; i <= 3; i++) {
            GreetingServiceOuterClass.HelloResponse response =
                    GreetingServiceOuterClass.HelloResponse.newBuilder()
                            .setGreeting("Hello there, " + name + " (" + i + ")")
                            .build();

            responseObserver.onNext(response);
        }
        responseObserver.onCompleted();
    }
}