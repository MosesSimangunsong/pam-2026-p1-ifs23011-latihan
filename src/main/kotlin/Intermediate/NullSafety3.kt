package Intermediate

data class User(val username: String, val isActive: Boolean)

fun getActiveUsernames(users: List<User>): List<String> =
    users.mapNotNull { user -> user.username.takeIf { user.isActive } }

fun main() {
    val allUsers = listOf(
        _root_ide_package_.Intermediate.User("alice123", true),
        _root_ide_package_.Intermediate.User("bob_the_builder", false),
        _root_ide_package_.Intermediate.User("charlie99", true)
    )

    println(getActiveUsernames(allUsers))
    // [alice123, charlie99]
}