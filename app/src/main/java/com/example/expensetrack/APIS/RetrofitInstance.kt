package com.example.expensetrack.APIS

import android.content.Context
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    const val BASE_URL = "https://dui-bugs-magical-sam.trycloudflare.com"


    private val noAuthRetrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    //val authApi: AuthApi = noAuthRetrofit.create(AuthApi::class.java)
    //val registerApi: RegisterApi = noAuthRetrofit.create(RegisterApi::class.java)

   /* inline fun <reified T> createAuthedApi(context: Context): T {
        val client = OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor(context))
            .build()

        val retrofitWithAuth = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        return retrofitWithAuth.create(T::class.java)
    }*/
    inline fun <reified T> createUnAuthedApi(): T {
        val client = OkHttpClient.Builder().build()

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        return retrofit.create(T::class.java)
    }
}
