package oop_133907_SebastianReinhart.week11

fun main() {
    println("=== TEST LET FUNCTION ===")

    val name: String? = "Alexander"

    // Mengeksekusi blok hanya jika objek tidak null
    val length = name?.let {
        println("Nama terdeteksi: $it")
        it.length
    }

    println("Panjang nama: $length")
}