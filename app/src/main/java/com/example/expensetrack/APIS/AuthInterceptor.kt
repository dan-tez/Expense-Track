package com.example.expensetrack.APIS

import android.content.Context
import okhttp3.Interceptor
import okhttp3.Response

/**
 * An OkHttp Interceptor that adds an Authorization header to outgoing requests.
 * It retrieves a saved authentication token from SharedPreferences.
 */
class AuthInterceptor(private val context: Context) : Interceptor {

    companion object {
        private const val PREFS_NAME = "auth_prefs"
        private const val TOKEN_KEY = "auth_token"
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val token = sharedPreferences.getString(TOKEN_KEY, null)
        val requestBuilder = originalRequest.newBuilder()

        if (token != null) {
            requestBuilder.addHeader("Authorization", "Bearer $token")
        }

        val newRequest = requestBuilder.build()

        return chain.proceed(newRequest)
    }
}
