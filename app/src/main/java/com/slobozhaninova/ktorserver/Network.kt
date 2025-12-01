package com.slobozhaninova.ktorserver

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST


@Module
@InstallIn(SingletonComponent::class)
class NetworkModule {
    @Provides
    fun retrofitProvider(): ApiService {
        return Retrofit.Builder()
            .baseUrl("http://10.0.2.2:8080/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

}


interface ApiService {
    @POST("/login")
    suspend fun login(@Body login: LoginRequest): LoginResponse
}

@Serializable
data class LoginRequest(
    @SerialName("login")
    val login: String,
    @SerialName("password")
    val password: String
)

@Serializable
data class LoginResponse(
    val token: String
)