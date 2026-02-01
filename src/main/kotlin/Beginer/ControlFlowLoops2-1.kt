package Beginer

fun main() {
    val SUPPORTED = setOf("HTTP", "HTTPS", "FTP")
    val requested = "smtp"

    // Hint: Gunakan .uppercase() agar "smtp" menjadi "SMTP"
    val isSupported = requested.uppercase() in SUPPORTED

    println("Support for $requested: $isSupported")
}