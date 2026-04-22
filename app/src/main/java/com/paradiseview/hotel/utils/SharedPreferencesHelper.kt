package com.paradiseview.hotel.utils

import android.content.Context
import android.content.SharedPreferences

object SharedPreferencesHelper {

    private const val PREF_NAME = "paradise_view_prefs"
    private const val KEY_USER_ID = "user_id"
    private const val KEY_USER_NAME = "user_name"
    private const val KEY_USER_EMAIL = "user_email"
    private const val KEY_IS_LOGGED_IN = "is_logged_in"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun saveUserSession(context: Context, userId: String, name: String, email: String) {
        getPrefs(context).edit().apply {
            putString(KEY_USER_ID, userId)
            putString(KEY_USER_NAME, name)
            putString(KEY_USER_EMAIL, email)
            putBoolean(KEY_IS_LOGGED_IN, true)
            apply()
        }
    }

    fun isLoggedIn(context: Context): Boolean =
        getPrefs(context).getBoolean(KEY_IS_LOGGED_IN, false)

    fun getCurrentUserId(context: Context): String =
        getPrefs(context).getString(KEY_USER_ID, "demo_user") ?: "demo_user"

    fun getCurrentUserName(context: Context): String =
        getPrefs(context).getString(KEY_USER_NAME, "User") ?: "User"

    fun getCurrentUserEmail(context: Context): String =
        getPrefs(context).getString(KEY_USER_EMAIL, "") ?: ""

    fun logout(context: Context) {
        getPrefs(context).edit().clear().apply()
    }
}
