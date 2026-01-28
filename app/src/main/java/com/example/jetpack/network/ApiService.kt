package com.example.jetpack.network

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * API接口定义示例
 */
interface ApiService {

    @GET("users")
    suspend fun getUsers(@Query("page") page: Int): ApiResponse<List<User>>

    companion object {
        fun create(): ApiService {
            return RetrofitClient.createService(ApiService::class.java)
        }
    }
}

/**
 * 通用API响应封装
 */
data class ApiResponse<T>(
    val code: Int,
    val message: String,
    val data: T?
)

/**
 * 用户数据模型示例
 */
data class User(
    val id: Int,
    val name: String,
    val email: String,
    val avatar: String
)
