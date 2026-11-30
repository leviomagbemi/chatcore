
# Overview

ChatCore is a console-based messaging application that I am building with Kotlin. It allows users to select a profile from three sample users, view available users, send messages, and read conversations.

I initially developed ChatCore to practice Kotlin fundamentals, including data classes, collections, functions, loops, conditional statements, and input validation. I have since expanded it to support networking, allowing the application to communicate with a separate server using TCP sockets.

The application consists of three main Kotlin files:

- `Main.kt` handles the console interface, profile selection, menu navigation, and messaging interactions.
- `ChatClient.kt` connects to the server, sends requests, and receives responses.
- `ChatServer.kt` listens for incoming connections, processes requests, manages registered users, and stores messages in memory.

To run ChatCore, open the project in IntelliJ IDEA and run `ChatServer.kt` first. The server will start listening for connections on port `5000`. Leave the server running and start `Main.kt` in a separate Run window.

After selecting a user profile, you can view available users, send messages to another user, or view existing conversations. To test communication between different profiles, exit the client and run `Main.kt` again with another profile while keeping the server running.

My purpose for developing ChatCore is to strengthen my understanding of Kotlin and network programming. Working on the client-server architecture has helped me explore how separate applications communicate, exchange data, and process requests over a network.

[Software Demo Video](https://youtu.be/vBUYC8lO5pQ)

# Network Communication

ChatCore uses a client-server architecture. The console application acts as the client, while a separate Kotlin program acts as the server.

The application uses TCP (Transmission Control Protocol) for communication. The server listens on port `5000`, and the client connects to `127.0.0.1`, which is the local computer's loopback address.

I implemented the networking functionality using Java's `ServerSocket` and `Socket` classes, which are accessible from Kotlin because it runs on the JVM. The client uses `PrintWriter` to send requests and `BufferedReader` to receive responses.

The client and server communicate through a simple text-based protocol. Each request is sent as a line of text, with the command and its parameters separated by the pipe character (`|`).

The application supports three request types:

1. `LIST_USERS` requests the list of registered users. The server responds with `USERS|count`, followed by each user's ID and name.

2. `SEND_MESSAGE|senderId|recipientId|message` sends a message from one user to another. The server validates and stores the message, then responds with `OK` if successful.

3. `VIEW_MESSAGES|userId|otherUserId` retrieves messages exchanged between two users. The server responds with `MESSAGES|count`, followed by the sender ID, recipient ID, and message text for each message.

For example, a client can send the following request:

`SEND_MESSAGE|1|2|Hello John!`

The server stores the message from Levi (user 1) to John (user 2) and responds with `OK`.

Each client request establishes a TCP connection, exchanges data with the server, and closes the connection after receiving a response.

The server currently processes connections one at a time and stores messages in memory. This means conversation history is lost when the server stops.

# Development Environment

I used IntelliJ IDEA to write, run, and test ChatCore. The application is written in Kotlin and runs on the Java Virtual Machine (JVM) using the Java Development Kit (JDK).

I used Kotlin's standard library for console input, collections, functions, and data handling.

For networking, I used Java's built-in `ServerSocket`, `Socket`, `BufferedReader`, and `PrintWriter` classes to establish TCP connections and exchange messages between the client and server.

The application does not use any external libraries or frameworks.

# Useful Websites

- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Kotlin Null Safety](https://kotlinlang.org/docs/null-safety.html)
- [Kotlin Collections](https://kotlinlang.org/docs/collections-overview.html)
- [Java ServerSocket Documentation](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/ServerSocket.html)
- [Java Socket Documentation](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/net/Socket.html)

# Future Work

- Add persistent storage so conversation history is preserved when the server stops.
- Support multiple client connections simultaneously using threads or asynchronous processing.
- Allow users to switch profiles without restarting the client application.
- Implement authentication and improve message security.
- Improve error handling, input validation, and the messaging protocol.
- Extend ChatCore into a mobile messaging application.