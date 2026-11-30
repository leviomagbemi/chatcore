
import java.io.IOException

/**
 * ChatCore - Console-Based Messaging Application
 *
 * Module 2 builds on the Module 1 menu and profile selection.
 * Users and messages now come from a TCP server instead of local data.
 */
fun main() {
    val client = ChatClient()

    // Module 1 created the sample users here.
    // Module 2 requests them from the server.
    val users = try {
        client.getUsers()
    } catch (error: IOException) {
        println("Unable to connect to ChatCore server: ${error.message}")
        println("Start ChatServer.kt first, then run Main.kt again.")
        return
    }

    if (users.isEmpty()) {
        println("There are no users available.")
        return
    }

    // Display the application welcome screen.
    println("========== CHATCORE ==========")
    println("Welcome to ChatCore!")
    println()

    // Reuse the Module 1 profile selection function.
    val currentUser = selectUser(users)

    println()
    println("Welcome, ${currentUser.name}!")
    println()

    // Keep the original four-option menu.
    // Options 2 and 3 now communicate with the server.
    while (true) {
        println("1. View Available Users")
        println("2. Start New Conversation")
        println("3. View Conversations")
        println("4. Exit")
        println()

        print("Enter your choice: ")
        val choice = readln().toIntOrNull()

        when (choice) {
            1 -> {
                println()
                println("Available Users:")

                showUsers(users)
                println()
            }

            2 -> {
                // Send a message using the TCP client.
                startConversation(currentUser, users, client)
            }

            3 -> {
                // Retrieve conversations from the server.
                viewConversations(currentUser, users, client)
            }

            4 -> {
                println("Exiting ChatCore...")
                break
            }

            else -> {
                println("Invalid choice. Please try again.")
                println()
            }
        }
    }
}

/**
 * Represents a registered ChatCore user.
 *
 * Retained from Module 1.
 */
data class User(
    val id: Int,
    val name: String
)

/**
 * Represents a message exchanged between two users.
 *
 * Added in Module 2.
 */
data class ChatMessage(
    val senderId: Int,
    val recipientId: Int,
    val text: String
)

/**
 * Displays registered user profiles.
 *
 * Retained from Module 1.
 */
fun showUsers(users: List<User>) {
    for ((id, name) in users) {
        println("$id. $name")
    }
}

/**
 * Searches for a user with the specified ID.
 *
 * Returns the matching user or null.
 * Retained from Module 1.
 */
fun getUser(id: Int, users: List<User>): User? {
    return users.find { it.id == id }
}

/**
 * Handles profile selection when ChatCore starts.
 *
 * Retained from Module 1.
 */
fun selectUser(users: List<User>): User {
    while (true) {
        println("Select Your Profile:")
        println()

        showUsers(users)

        println()
        print("Enter your user ID: ")

        val userId = readln().toIntOrNull()

        if (userId == null) {
            println("Invalid input. Please enter a number.")
            println()
            continue
        }

        val user = getUser(userId, users)

        if (user == null) {
            println("User not found! Please try again.")
            println()
            continue
        }

        return user
    }
}

/**
 * Starts a conversation with another ChatCore user.
 *
 * Added in Module 2 to replace the original
 * "Starting conversations..." placeholder.
 */
fun startConversation(
    currentUser: User,
    users: List<User>,
    client: ChatClient
) {
    println()
    println("Who would you like to message?")

    // Exclude the current user from the recipient list.
    showUsers(users.filter { it.id != currentUser.id })

    println()
    print("Enter recipient ID (0 to cancel): ")

    val recipientId = readln().toIntOrNull()

    if (recipientId == 0) {
        return
    }

    val recipient = recipientId?.let {
        getUser(it, users)
    }

    if (recipient == null || recipient.id == currentUser.id) {
        println("Invalid recipient.")
        println()
        return
    }

    print("Enter your message: ")
    val text = readln().trim()

    if (text.isEmpty()) {
        println("You cannot send an empty message.")
        println()
        return
    }

    try {
        // Send the message to the server over TCP.
        client.sendMessage(
            currentUser.id,
            recipient.id,
            text
        )

        println("Message sent to ${recipient.name}!")
        println()

    } catch (error: IOException) {
        println("Unable to send message: ${error.message}")
        println()
    }
}

/**
 * Displays conversations involving the current user.
 *
 * Added in Module 2 to replace the original
 * "Loading conversations..." placeholder.
 */
fun viewConversations(
    currentUser: User,
    users: List<User>,
    client: ChatClient
) {
    println()
    var foundMessages = false

    try {
        for (otherUser in users) {
            if (otherUser.id == currentUser.id) {
                continue
            }

            // Fetch messages between the two users.
            val messages = client.getMessages(
                currentUser.id,
                otherUser.id
            )

            if (messages.isEmpty()) {
                continue
            }

            foundMessages = true

            println("Conversation with ${otherUser.name}:")

            for (message in messages) {
                val sender = if (
                    message.senderId == currentUser.id
                ) {
                    "You"
                } else {
                    otherUser.name
                }

                println("$sender: ${message.text}")
            }

            println()
        }

        if (!foundMessages) {
            println("No conversations yet.")
            println()
        }

    } catch (error: IOException) {
        println("Unable to load conversations: ${error.message}")
        println()
    }
}