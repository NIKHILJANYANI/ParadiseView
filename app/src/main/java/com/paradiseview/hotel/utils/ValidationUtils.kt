package com.paradiseview.hotel.utils

object ValidationUtils {

    fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun isValidPassword(password: String): Boolean {
        return password.length >= 6
    }

    fun isValidPhone(phone: String): Boolean {
        val cleaned = phone.replace("+91", "").replace(" ", "").replace("-", "")
        return cleaned.length == 10 && cleaned.all { it.isDigit() }
    }

    fun isValidName(name: String): Boolean {
        return name.trim().length >= 2
    }

    fun hashPassword(password: String): String {
        // Simple hash for demo purposes - in production use BCrypt
        return password.hashCode().toString()
    }
}
