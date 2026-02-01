package Beginer

fun main() {
    val SUPPORTED = setOf("HTTP", "HTTPS", "FTP")
    val requested = "smtp"

    // Mengecek apakah protokol yang diminta ada di dalam set SUPPORTED
    // Menggunakan .uppercase() karena isi SUPPORTED semuanya huruf kapital
    val isSupported = requested.uppercase() in SUPPORTED

    println("Support for $requested: $isSupported")
}
