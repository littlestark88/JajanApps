package com.jajan.jajanapps.utils.preferences

import android.content.Context
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.IS_CREATED_STORE
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.IS_VERIFICATION_USER
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.TOKEN
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.USER
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.USER_ID
import androidx.core.content.edit
import com.jajan.jajanapps.utils.preferences.ResponsePreferencesKeys.STORE_ID


class ResponsePreferences(context: Context) {
    private val userPreferences = context.getSharedPreferences(USER, Context.MODE_PRIVATE)

    fun saveUserResponse(token: String, userId: String, isVerificationUser: Boolean) {
        userPreferences.edit {
            putString(TOKEN, token)
            putString(USER_ID, userId)
            putBoolean(IS_VERIFICATION_USER, isVerificationUser)
        }
    }

    fun saveStoreId(storeId: String) {
        userPreferences.edit {
            putString(STORE_ID, storeId)
        }
    }

    fun getToken(): String? {
        return userPreferences.getString(TOKEN, "")
    }

    fun getUserId(): String? {
        return userPreferences.getString(USER_ID, "")
    }

    fun getStoreId(): String? {
        return userPreferences.getString(STORE_ID, "")
    }

    fun getIsVerificationUser(): Boolean {
        return userPreferences.getBoolean(IS_VERIFICATION_USER, false)

    }

    fun saveStoreResponse() {
        val editor = userPreferences.edit()
        editor.apply()
        editor.putBoolean(IS_CREATED_STORE, false)
        editor.apply()
    }

    fun getIsCreatedStore(): Boolean {
        return userPreferences.getBoolean(IS_CREATED_STORE, false)
    }

    fun clearPreferences() {
        userPreferences.edit {
            clear()
            apply()
        }
    }

}