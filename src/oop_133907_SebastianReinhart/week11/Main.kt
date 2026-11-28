package oop_133907_SebastianReinhart.week11

fun main() {
    println("=== TEST EXTENSION FUNCTIONS ===")

    val name = "Sebastian"

    println(name.addHello())
    println(name.reverseString())

    val nullableText: String? = null
    println("Safe Length: ${nullableText.safeLength()}")
}