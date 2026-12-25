package com.example.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;

import java.util.concurrent.CountDownLatch;

public class GreetingClient {
    public static void main(String[] args) throws InterruptedException {
        ManagedChannel channel = ManagedChannelBuilder
                .forAddress("localhost", 8080)
                .usePlaintext()
                .build();

        CountDownLatch latch = new CountDownLatch(1);

        GreetingServiceGrpc.GreetingServiceStub stub =
                GreetingServiceGrpc.newStub(channel);

        GreetingServiceOuterClass.HelloRequest request =
                GreetingServiceOuterClass.HelloRequest.newBuilder()
                        .setName("Alice")
                        .addHobbies("Reading")
                        .addHobbies("Programming")
                        .build();

        stub.greeting(request, new StreamObserver<GreetingServiceOuterClass.HelloResponse>() {
            @Override
            public void onNext(GreetingServiceOuterClass.HelloResponse response) {
                System.out.println("Server response: " + response.getGreeting());
            }

            @Override
            public void onError(Throwable t) {
                t.printStackTrace();
                channel.shutdown();
                latch.countDown();
            }

            @Override
            public void onCompleted() {
                channel.shutdown();
                latch.countDown();
            }
        });

        latch.await();
    }
}