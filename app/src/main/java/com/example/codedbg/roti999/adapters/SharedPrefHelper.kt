package com.example.codedbg.roti999.adapters

import android.content.Context

object SharedPrefHelper {

    private const val PREF_NAME = "UserPrefs"
    private const val KEY_NAME = "user_name"
    private const val KEY_ADDRESS = "user_address"
    private const val KEY_MOBILE = "user_mobile"

    fun saveUserDetails(context: Context, name: String, address: String, mobile: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putString(KEY_NAME, name)
            .putString(KEY_ADDRESS, address)
            .putString(KEY_MOBILE, mobile)
            .apply()
    }

    fun getName(context: Context): String {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY_NAME, "") ?: ""
    }

    fun getAddress(context: Context): String {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY_ADDRESS, "") ?: ""
    }

    fun getMobile(context: Context): String {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
            .getString(KEY_MOBILE, "") ?: ""
    }
}