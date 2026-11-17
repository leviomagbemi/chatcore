
/**
 * ChatCore - Console-Based Messaging Application
 *
 * ChatCore allows users to select a profile, view other users,
 * start conversations, and exchange messages.
 */

fun main() {
    // Create sample user profiles for the messaging application.
    val user1 = User(1, "Levi")
    val user2 = User(2, "John")
    val user3 = User(3, "Sarah")

    // Store all registered users in one collection.
    val users = listOf(user1, user2, user3)

    // Display the application welcome screen.
    println("========== CHATCORE ==========")
    println("Welcome to ChatCore!")
    println()

    // Identify the person using ChatCore before opening the menu.
    val currentUser = selectUser(users)

    println()
    println("Welcome, ${currentUser.name}!")
    println()

    // Keep the application running until the user chooses to exit.
    while (true) {
        println("1. View Available Users")
        println("2. Start New Conversation")
        println("3. View Conversations")
        println("4. Exit")
        println()

        print("Enter your choice: ")
        val choice = readln().toIntOrNull()

        // Process the selected menu option.
        when (choice) {
            1 -> {
                println()
                println("Available Users:")

                // Display the registered user profiles.
                showUsers(users)
                println()
            }

            2 -> {
                // Conversation creation will be implemented here.
                println("Starting conversations...")
            }

            3 -> {
                // Existing conversations will be displayed here.
                println("Loading conversations...")
            }

            4 -> {
                // End the application when Exit is selected.
                println("Exiting ChatCore...")
                break
            }

            else -> {
                // Reject unsupported menu selections.
                println("Invalid choice. Please try again.")
            }
        }
    }
}

/**
 * Represents a registered ChatCore user.
 *
 * Each user has an ID for identification and a display name.
 */
data class User(
    val id: Int,
    val name: String
)

/**
 * Displays the profiles of all registered users.
 *
 * This function is reused during profile selection and
 * when the user chooses to view available users.
 */
fun showUsers(users: List<User>) {
    for ((id, name) in users) {
        println("$id. $name")
    }
}

/**
 * Searches for a user with the specified ID.
 *
 * Returns the matching user if found, otherwise null.
 *
 * The return type User? is nullable because the requested
 * ID might not belong to any registered user.
 */
fun getUser(id: Int, users: List<User>): User? {
    return users.find { it.id == id }
}

/**
 * Handles profile selection when ChatCore starts.
 *
 * The user must select a valid profile before accessing
 * the main menu. Invalid entries trigger another attempt.
 *
 * Return type User (without ?) guarantees this function
 * returns an actual user rather than null.
 */
fun selectUser(users: List<User>): User {
    while (true) {
        println("Select Your Profile:")
        println()

        showUsers(users)

        println()
        print("Enter your user ID: ")

        // Int? allows invalid numeric input to produce null.
        val userId = readln().toIntOrNull()

        if (userId == null) {
            println("Invalid input. Please enter a number.")
            println()
            continue
        }

        // Kotlin smart casting now treats userId as Int,
        // because null input has already been rejected.
        val user = getUser(userId, users)

        if (user == null) {
            println("User not found! Please try again.")
            println()
            continue
        }

        // A valid user has been found, so profile selection ends.
        return user
    }
}
