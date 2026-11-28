package oop_133907_SebastianReinhart.week12

fun main() {
    println("=== TEST RUNCATCHING ===")

    val result: Result<Int> = runCatching {
        "42X".toInt()
    }
}