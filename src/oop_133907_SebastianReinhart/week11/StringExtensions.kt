package oop_133907_SebastianReinhart.week11

fun String.addHello(): String {
    return "Hello, $this"
}

fun String.reverseString(): String {
    return this.reversed()
}

fun String?.safeLength(): Int {
    return this?.length ?: 0
}