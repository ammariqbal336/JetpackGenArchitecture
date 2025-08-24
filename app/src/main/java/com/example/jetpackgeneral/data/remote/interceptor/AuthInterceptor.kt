package com.example.jetpackgeneral.data.remote.interceptor

import android.util.Log
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AuthInterceptor @Inject constructor(
    private val tokenProvider: TokenProvider // e.g. DataStore/SharedPref wrapper
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val token = tokenProvider.getToken()  // fetch token (synchronously for OkHttp)

        val newRequest = if (!token.isNullOrEmpty()) {
            request.newBuilder()
                .addHeader("Authorization", "Bearer $token")
                .build()
        } else {
            request
        }
        Log.d("AuthInterceptor Request URL",newRequest.url.toString())
        for ((name, value) in newRequest.headers) {
            Log.d("AuthInterceptor Header", "➡️ Request Header: $name = $value")
        }
        Log.d("AuthInterceptor Request Body",newRequest.body.toString())
        val response = chain.proceed(newRequest)

        // 🔹 Log all response headers
        Log.d("AuthInterceptor", "⬅️ Response Code: ${response.code}")
        // Clone body for logging
        val responseBody = response.peekBody(Long.MAX_VALUE).string()
        val singleLineBody = responseBody.replace("\n", "").replace("\r", "").replace("\t", " ")

        Log.d("AuthInterceptor", "⬅️ Response Body: ${singleLineBody}")


        return response
    }
}