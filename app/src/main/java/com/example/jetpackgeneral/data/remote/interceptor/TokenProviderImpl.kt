package com.example.jetpackgeneral.data.remote.interceptor

import android.content.SharedPreferences
import javax.inject.Inject

class TokenProviderImpl @Inject constructor(
    private val prefs: SharedPreferences
) : TokenProvider {
    override fun getToken(): String? = prefs.getString("auth_token", null)
}