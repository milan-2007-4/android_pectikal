import java.util.Scanner

fun main() {
    val sc = Scanner(System.`in`)
    print("Enter radius: ")
    val r = sc.nextDouble()

    val area = 3.14 * r * r
    println("Area of Circle = $area")
}
