
import java.io.IOException
import java.io.PrintWriter
import java.net.Socket

/**
 * ChatCore TCP Client
 *
 * Connects the console application to the server.
 * Each request opens a connection and closes it
 * after the server responds.
 */
class ChatClient(
    private val host: String = "127.0.0.1",
    private val port: Int = 5000
) {

    /**
     * Requests registered users from the server.
     */
    fun getUsers(): List<User> {
        Socket(host, port).use { socket ->

            val reader = socket.getInputStream()
                .bufferedReader(Charsets.UTF_8)

            val writer = PrintWriter(
                socket.getOutputStream().writer(Charsets.UTF_8),
                true
            )

            writer.println("LIST_USERS")

            val header = reader.readLine()
                ?: throw IOException("No response from server")

            if (!header.startsWith("USERS|")) {
                throw IOException(header)
            }

            val count = header.substringAfter("|")
                .toIntOrNull()
                ?: throw IOException("Invalid user count")

            val users = mutableListOf<User>()

            repeat(count) {
                val line = reader.readLine()
                    ?: throw IOException("Incomplete user list")

                val parts = line.split("|", limit = 2)

                if (parts.size != 2) {
                    throw IOException("Invalid user data")
                }

                val id = parts[0].toIntOrNull()
                    ?: throw IOException("Invalid user ID")

                users.add(User(id, parts[1]))
            }

            return users
        }
    }

    /**
     * Sends a message from one user to another.
     */
    fun sendMessage(
        senderId: Int,
        recipientId: Int,
        text: String
    ) {
        Socket(host, port).use { socket ->

            val reader = socket.getInputStream()
                .bufferedReader(Charsets.UTF_8)

            val writer = PrintWriter(
                socket.getOutputStream().writer(Charsets.UTF_8),
                true
            )

            writer.println(
                "SEND_MESSAGE|$senderId|$recipientId|$text"
            )

            val response = reader.readLine()
                ?: throw IOException("No response from server")

            if (response != "OK") {
                throw IOException(
                    response.removePrefix("ERROR|")
                )
            }
        }
    }

    /**
     * Retrieves the conversation between two users.
     */
    fun getMessages(
        userId: Int,
        otherUserId: Int
    ): List<ChatMessage> {

        Socket(host, port).use { socket ->

            val reader = socket.getInputStream()
                .bufferedReader(Charsets.UTF_8)

            val writer = PrintWriter(
                socket.getOutputStream().writer(Charsets.UTF_8),
                true
            )

            writer.println(
                "VIEW_MESSAGES|$userId|$otherUserId"
            )

            val header = reader.readLine()
                ?: throw IOException("No response from server")

            if (!header.startsWith("MESSAGES|")) {
                throw IOException(
                    header.removePrefix("ERROR|")
                )
            }

            val count = header.substringAfter("|")
                .toIntOrNull()
                ?: throw IOException("Invalid message count")

            val messages = mutableListOf<ChatMessage>()

            repeat(count) {
                val line = reader.readLine()
                    ?: throw IOException("Incomplete message list")

                val parts = line.split("|", limit = 3)

                if (parts.size != 3) {
                    throw IOException("Invalid message data")
                }

                val senderId = parts[0].toIntOrNull()
                    ?: throw IOException("Invalid sender ID")

                val recipientId = parts[1].toIntOrNull()
                    ?: throw IOException("Invalid recipient ID")

                messages.add(
                    ChatMessage(
                        senderId,
                        recipientId,
                        parts[2]
                    )
                )
            }

            return messages
        }
    }
}