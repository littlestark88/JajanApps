package com.jajan.jajanapps.utils.preferences

import android.content.Context
import com.jajan.jajanapps.utils.preferences.UserPreferencesKeys.IS_VERIFICATION_USER
import com.jajan.jajanapps.utils.preferences.UserPreferencesKeys.TOKEN
import com.jajan.jajanapps.utils.preferences.UserPreferencesKeys.USER
import com.jajan.jajanapps.utils.preferences.UserPreferencesKeys.USER_ID


class UserPreferences(context: Context) {
    private val userPreferences = context.getSharedPreferences(USER, Context.MODE_PRIVATE)

    fun saveUserResponse(token: String, userId: String, isVerificationUser: Boolean) {
        val editor = userPreferences.edit()
        editor.putString(TOKEN, token)
        editor.putString(USER_ID, userId)
        editor.putBoolean(IS_VERIFICATION_USER, isVerificationUser)
        editor.apply()
    }

    fun getToken(): String? {
        return userPreferences.getString(TOKEN, "")
    }

    fun getUserId(): String? {
        return userPreferences.getString(USER_ID, "")
    }

    fun getIsVerificationUser(): Boolean {
        return userPreferences.getBoolean(IS_VERIFICATION_USER, false)

    }

}