
import java.io.PrintWriter
import java.net.ServerSocket

/**
 * ChatCore TCP Server
 *
 * Receives requests from ChatCore clients,
 * manages registered users, and stores messages.
 */
fun main() {

    // The original sample users from Module 1.
    // These now belong to the server.
    val user1 = User(1, "Levi")
    val user2 = User(2, "John")
    val user3 = User(3, "Sarah")

    val users = listOf(user1, user2, user3)

    // Store messages in memory while the server runs.
    val messages = mutableListOf<ChatMessage>()

    // Start listening for TCP connections on port 5000.
    ServerSocket(5000).use { server ->

        println("ChatCore server listening on port 5000...")

        // Accept client connections continuously.
        // This basic server handles requests one at a time.
        while (true) {

            server.accept().use { socket ->

                val reader = socket.getInputStream()
                    .bufferedReader(Charsets.UTF_8)

                val writer = PrintWriter(
                    socket.getOutputStream().writer(Charsets.UTF_8),
                    true
                )

                val request = reader.readLine()

                if (request == null) {
                    writer.println("ERROR|Empty request")

                } else {

                    // Separate the command from its arguments.
                    val parts = request.split("|", limit = 4)

                    when (parts[0]) {

                        // Return all registered users.
                        "LIST_USERS" -> {

                            writer.println("USERS|${users.size}")

                            for (user in users) {
                                writer.println(
                                    "${user.id}|${user.name}"
                                )
                            }
                        }

                        // Receive and store a message.
                        "SEND_MESSAGE" -> {

                            val senderId = parts.getOrNull(1)
                                ?.toIntOrNull()

                            val recipientId = parts.getOrNull(2)
                                ?.toIntOrNull()

                            val text = parts.getOrNull(3)

                            // Validate the message request.
                            if (
                                senderId == null ||
                                recipientId == null ||
                                text.isNullOrBlank() ||
                                senderId == recipientId ||
                                users.none { it.id == senderId } ||
                                users.none { it.id == recipientId }
                            ) {
                                writer.println(
                                    "ERROR|Invalid message request"
                                )

                            } else {

                                messages.add(
                                    ChatMessage(
                                        senderId,
                                        recipientId,
                                        text
                                    )
                                )

                                println(
                                    "Message received: " +
                                            "$senderId -> $recipientId"
                                )

                                writer.println("OK")
                            }
                        }

                        // Return messages between two users.
                        "VIEW_MESSAGES" -> {

                            val firstId = parts.getOrNull(1)
                                ?.toIntOrNull()

                            val secondId = parts.getOrNull(2)
                                ?.toIntOrNull()

                            if (
                                firstId == null ||
                                secondId == null ||
                                users.none { it.id == firstId } ||
                                users.none { it.id == secondId }
                            ) {
                                writer.println(
                                    "ERROR|Invalid conversation request"
                                )

                            } else {

                                val conversation = messages.filter {
                                    (
                                            it.senderId == firstId &&
                                                    it.recipientId == secondId
                                            ) || (
                                            it.senderId == secondId &&
                                                    it.recipientId == firstId
                                            )
                                }

                                writer.println(
                                    "MESSAGES|${conversation.size}"
                                )

                                for (message in conversation) {
                                    writer.println(
                                        "${message.senderId}|" +
                                                "${message.recipientId}|" +
                                                message.text
                                    )
                                }
                            }
                        }

                        else -> {
                            writer.println("ERROR|Unknown command")
                        }
                    }
                }
            }
        }
    }
}
