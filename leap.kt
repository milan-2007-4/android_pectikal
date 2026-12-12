import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    print("Enter a year: ")
    val year = sc.nextInt()

    val isLeap = when {
        year % 400 == 0 -> true
        year % 100 == 0 -> false
        year % 4 == 0 -> true
        else -> false
    }

    if (isLeap) {
        println("$year is a Leap Year")
    } else {
        println("$year is not a Leap Year")
    }
}
