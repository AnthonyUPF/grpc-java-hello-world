package com.example.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

public class App {
    public static void main(String[] args) throws IOException, InterruptedException {

        System.out.println("Starting gRPC server ...");

        Server server = ServerBuilder
                .forPort(8080)
                .addService(new GreetingServiceImpl())
                .build();

        server.start();

        System.out.println("gRPC server started on port 8080");

        server.awaitTermination();
    }
}