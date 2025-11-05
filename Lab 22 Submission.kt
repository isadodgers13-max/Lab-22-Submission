-------------------------------------------------------
fun findNonNullMax(a: Int?, b: Int?): Int? {
    return when {
        a == null && b == null -> null
        a == null -> b
        b == null -> a
        else -> if (a > b) a else b
    }
}
---------------------------------------------------------
fun main() {
    println(findNonNullMax(10, 20))   // 20
    println(findNonNullMax(null, 15)) // 15
    println(findNonNullMax(8, null))  // 8
    println(findNonNullMax(null, null)) // null
}
---------------------------------------------------------
final class UserProfile(
    val name: String,
    val age: Int,
    val email: String?
) {
    fun printUserProfile() {
        println("Name: $name")
        println("Age: $age")
        if (email != null)
            println("Email: $email")
        else
            println("No email provided.")
    }
}
----------------------------------------------------------
fun main() {
    val user1 = UserProfile("Alice", 25, "alice@example.com")
    val user2 = UserProfile("Bob", 30, null)

    user1.printUserProfile()
    println()
    user2.printUserProfile()
}
---------------------------------------------------------
