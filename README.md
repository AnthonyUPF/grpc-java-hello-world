# gRPC Java - Hello World

A local Java implementation of a gRPC service using Protocol Buffers, Maven, and server-side streaming.

This project is based on Google's **Cloud gRPC Java** codelab, adapted to run entirely in a local Ubuntu environment using WSL2. No Google Cloud account or cloud resources are required.

## Learning Objectives

- Understand Protocol Buffers and `.proto` files.
- Define gRPC services and messages.
- Implement a gRPC server using Java.
- Implement a gRPC client using Java.
- Understand server-side streaming with gRPC.
- Use `StreamObserver` to send and receive multiple responses asynchronously.

## Technologies

- Java 21
- Apache Maven
- gRPC Java 1.86.0
- Protocol Buffers 4.37.1
- Ubuntu 22.04 on WSL2
- IntelliJ IDEA

## Project Structure

```text
curso-02/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           └── grpc/
│       │               ├── App.java
│       │               ├── GreetingClient.java
│       │               └── GreetingServiceImpl.java
│       └── proto/
│           └── GreetingService.proto
├── target/
├── pom.xml
├── classpath.txt
└── README.md
```

Generated Java and gRPC classes are created automatically under `target/generated-sources/` when the project is built.

## Protocol Buffers Definition

The service is defined in `GreetingService.proto`.

It contains:

- `HelloRequest`: the client request, including a name and a list of hobbies.
- `HelloResponse`: the server response, containing a greeting message.
- `GreetingService`: a gRPC service with a server-streaming RPC method.

```protobuf
syntax = "proto3";

package com.example.grpc;

message HelloRequest {
    string name = 1;
    repeated string hobbies = 2;
}

message HelloResponse {
    string greeting = 1;
}

service GreetingService {
    rpc greeting(HelloRequest) returns (stream HelloResponse);
}
```

The `stream` keyword indicates that the server can send multiple responses for a single client request.

## Build the Project

From the project root directory, run:

```bash
mvn -DskipTests package
```

This command compiles the project, generates the Java classes from the Protocol Buffers definition, and packages the application.

## Generate the Runtime Classpath

Run:

```bash
mvn dependency:build-classpath -Dmdep.outputFile=classpath.txt
```

This creates a file containing the dependencies required to run the application.

## Run the gRPC Server

Open a terminal and execute:

```bash
java -cp "target/classes:$(cat classpath.txt)" com.example.grpc.App
```

The server starts on port `8080`.

Expected output:

```text
Starting gRPC server ...
gRPC server started on port 8080
```

Keep this terminal open while the server is running.

## Run the gRPC Client

Open a second terminal and execute:

```bash
java -cp "target/classes:$(cat classpath.txt)" com.example.grpc.GreetingClient
```

The client sends a request containing the name `Alice` and two hobbies.

The server responds with three separate greeting messages.

Expected output:

```text
Server response: Hello there, Alice (1)
Server response: Hello there, Alice (2)
Server response: Hello there, Alice (3)
```

## Server-Side Streaming

This project demonstrates server-side streaming.

The client sends a single request, and the server sends multiple responses through the same RPC call.

The implementation uses:

- `StreamObserver.onNext()`: sends an individual response.
- `StreamObserver.onCompleted()`: indicates that the response stream has finished.
- `StreamObserver.onError()`: handles communication errors on the client side.
- `CountDownLatch`: keeps the client running until the asynchronous response stream finishes.

## Environment

The project was developed and tested locally using:

- Ubuntu 22.04 LTS on WSL2.
- OpenJDK 21.
- Apache Maven 3.10.0.
- IntelliJ IDEA 2026.

## Cloud Independence

Although the original learning material is titled *Cloud gRPC Java*, this implementation runs entirely on a local machine.

No Google Cloud services, Cloud Shell, `gcloud` commands, billing account, or cloud resources are needed.

## References

- [gRPC Java](https://github.com/grpc/grpc-java)
- [Protocol Buffers](https://protobuf.dev/)
- [gRPC Java Demos](https://github.com/saturnism/grpc-java-demos/)
- [Streaming Example](https://github.com/saturnism/grpc-java-demos/tree/master/streaming-example)
- [Original Google Codelab](https://codelabs.developers.google.com/codelabs/cloud-grpc-java)