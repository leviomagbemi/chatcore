# Overview

ChatCore is a console-based messaging application that I am building with Kotlin. The current version lets a person select a profile from three sample users, view available users, and navigate a menu. It checks for invalid input and asks the person to choose again when a profile cannot be found. The options for starting and viewing conversations are displayed but are not functional yet.

I am developing ChatCore to strengthen my understanding of Kotlin and build a foundation that I can expand into a more complete messaging application. So far, I have practiced using data classes, lists, functions, loops, and conditional statements. I also learned how nullable types work, how `toIntOrNull()` helps handle invalid input, and how Kotlin can recognize that a value is no longer null after it has been checked.

[Software Demo Video](VIDEO_LINK_TO_BE_ADDED)

# Development Environment

I used IntelliJ IDEA to write and run the program. I used Kotlin for the application and the Java Development Kit (JDK) to run it on the JVM. The program currently uses Kotlin's standard library for console input, collections, and searching for users. I have not added any external libraries.

# Useful Websites

- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Kotlin Null Safety](https://kotlinlang.org/docs/null-safety.html)
- [Kotlin Collections](https://kotlinlang.org/docs/collections-overview.html)

# Future Work

- Add a `Message` data class and a mutable collection to store messages during a session.
- Allow the active user to start a conversation and send a message to another user.
- Display conversation history and allow users to reply to messages.
- Support switching profiles so different users can view their conversations.
- Test the messaging features, handle more invalid inputs, and improve the console interface.
