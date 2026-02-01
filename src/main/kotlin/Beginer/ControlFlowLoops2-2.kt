package Beginer

fun main() {
    // Hint 1: Gunakan for loop dari 1 sampai 100
    for (i in 1..100) {
        // Hint 1 & 2: Gunakan when dan operator modulo (%)
        val result = when {
            i % 15 == 0 -> "fizzbuzz" // Habis dibagi 3 DAN 5
            i % 3 == 0 -> "fizz"     // Habis dibagi 3
            i % 5 == 0 -> "buzz"     // Habis dibagi 5
            else -> i.toString()     // Jika tidak keduanya, cetak angkanya
        }
        println(result)
    }
}