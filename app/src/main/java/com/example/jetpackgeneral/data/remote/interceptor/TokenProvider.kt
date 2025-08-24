package com.example.jetpackgeneral.data.remote.interceptor

interface TokenProvider {
    fun getToken(): String?
}