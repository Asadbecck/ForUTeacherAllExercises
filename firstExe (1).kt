// 1. Variables
fun exercise1_1() {
    val city = "Tashkent"
    var temperature = 18.5
    temperature = 21.0
    println("$city: $temperature")
}

fun exercise1_2() {
    val price = 3000
    var stock = 10
    var total = 0
    repeat(3) {
        stock--
        total += price
        println("Stock: $stock, Total collected: $total")
    }
    println("Grand total collected: $total")
}

// 2. Strings
fun exercise2_1() {
    val customer = "Diyor"
    val total = 145000
    println("Hi $customer, your order of $total so'm is confirmed.")
    println("Free delivery: ${if (total >= 100000) "Yes" else "No"}")
}

fun printReceipt(item: String, price: Int) {
    println(
        """
        Item: "$item"
        Price: $$price
        Thank you for your purchase!
        """.trimIndent()
    )
}

fun exercise2_2() {
    printReceipt("Kotlin Mug", 12)
    printReceipt("Kotlin Sticker Pack", 5)
}

// 3. Operators
fun exercise3_1() {
    println(9 / 4)       // 2
    println(9.0 / 4)     // 2.25
    println(9 % 4)       // 1
    println(9 / 4.0)     // 2.25
    println(2 + 3 * 5)   // 17
    println((2 + 3) * 5) // 25
}

// 4. Collections
fun exercise4_1() {
    println(listOf("Song A", "Song B", "Song C", "Song D", "Song E"))

    val likedSongs = mutableListOf("Song A", "Song C")
    likedSongs.add("Song F")
    println(likedSongs)
}

fun exercise4_2() {
    val menu = mapOf("Coffee" to 15000, "Tea" to 10000, "Croissant" to 12000, "Bagel" to 18000)

    for ((name, price) in menu) println("$name costs $price")

    println("Total menu price: ${menu.values.sum()}")
    println("Cheapest: ${menu.minBy { it.value }.key}, Priciest: ${menu.maxBy { it.value }.key}")
}

fun exercise4_3() {
    val signIns = listOf("Aziz", "Nodira", "Aziz", "Bekzod", "Nodira", "Aziz")
    val attendance = signIns.toSet().associateWith { true }
    println(attendance)
    println("Present: ${attendance.size} students")
}

// 5. Control flow
fun exercise5_1(score: Int) = when {
    score >= 90 -> "A"
    score >= 80 -> "B"
    score >= 70 -> "C"
    score >= 60 -> "D"
    else -> "F"
}

fun exercise5_2() {
    for (i in 25 downTo 0 step 5) println(i)
    println("Liftoff!")
}

fun exercise5_3() {
    val attempts = listOf(1111, 4321, 9999)
    val correctPin = 4321

    attempts.takeWhile { it != correctPin }.forEach { println("Wrong PIN: $it") }
    println(if (correctPin in attempts) "Card unlocked" else "Card locked")
}

fun exercise5_4() {
    for (n in 1..30) {
        println(
            when {
                n % 15 == 0 -> "FizzBuzz"
                n % 3 == 0 -> "Fizz"
                n % 5 == 0 -> "Buzz"
                else -> n
            }
        )
    }
}

// 6. Functions
fun notify(message: String, channel: String = "Email") = "[$channel] $message"

fun exercise6_1() {
    println(notify("Server restarted"))
    println(notify("Server restarted", "SMS"))
    println(notify(channel = "Push", message = "Server restarted"))
}

fun absoluteValue(x: Int) = if (x < 0) -x else x

fun isPassing(score: Int) = score >= 60

fun exercise6_3() {
    val scores = listOf(45, 60, 82, 59, 91, 60, 33)
    println(scores.filter(::isPassing))
}

fun digitSum(n: Int) = n.toString().sumOf { it.digitToInt() }

fun exercise6_4() {
    println(digitSum(1234))
    println(digitSum(507))
}

// 7. Classes
class BasicBook(val title: String, val author: String, val pages: Int)

fun exercise7_1() {
    val book1 = BasicBook("Atomic Habits", "James Clear", 320)
    val book2 = BasicBook("Kotlin in Action", "Dmitry Jemerov", 360)
    println("${book1.title} by ${book1.author}")
    println("${book2.title} by ${book2.author}")
}

data class Book(val title: String, val author: String, val pages: Int)

fun exercise7_2() {
    val book1 = Book("Atomic Habits", "James Clear", 320)
    val book2 = Book("Atomic Habits", "James Clear", 320)
    println(book1)
    println(book1 == book2)
    println(book1.copy(pages = 340))
}

class Student(val name: String, val grades: List<Int>) {
    fun average() = grades.average()
}

fun exercise7_3() {
    listOf(
        Student("Amina", listOf(85, 90, 78)),
        Student("Diyor", listOf(60, 72, 68, 74))
    ).forEach { println("${it.name}: ${it.average()}") }
}

// 8. Null safety
fun exercise8_1() {
    var nickname: String? = null
    println(nickname?.length ?: 0)

    nickname = "Shery"
    println(nickname.length)
}

fun describeString(text: String?) = text?.takeIf { it.isNotEmpty() } ?: "empty or null"

fun exercise8_3() {
    val readings = listOf(null, null, "23.5", "19.1", null)
    println(readings.firstNotNullOfOrNull { it } ?: "No data")
}

fun main() {
    exercise1_1()
    exercise1_2()
    exercise2_1()
    exercise2_2()
    exercise3_1()
    exercise4_1()
    exercise4_2()
    exercise4_3()
    println(exercise5_1(85))
    exercise5_2()
    exercise5_3()
    exercise5_4()
    exercise6_1()
    println(absoluteValue(-15))
    exercise6_3()
    exercise6_4()
    exercise7_1()
    exercise7_2()
    exercise7_3()
    exercise8_1()
    println(describeString(null))
    println(describeString("Kotlin"))
    exercise8_3()
}
