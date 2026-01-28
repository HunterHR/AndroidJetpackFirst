package com.example.jetpack.repository

import androidx.lifecycle.LiveData
import com.example.jetpack.database.AppDatabase
import com.example.jetpack.database.UserEntity
import com.example.jetpack.network.ApiService
import com.example.jetpack.network.NetworkResult
import com.example.jetpack.network.User
import com.example.jetpack.network.safeApiCall

/**
 * 用户数据仓库，统一管理本地和远程数据源
 */
class UserRepository {

    private val apiService = ApiService.create()
    private val userDao = AppDatabase.getInstance().userDao()

    /**
     * 获取本地用户列表
     */
    fun getLocalUsers(): LiveData<List<UserEntity>> {
        return userDao.getAllUsers()
    }

    /**
     * 从网络获取用户列表
     */
    suspend fun fetchUsersFromNetwork(page: Int): NetworkResult<List<User>> {
        return safeApiCall {
            val response = apiService.getUsers(page)
            if (response.code == 200 && response.data != null) {
                // 保存到本地数据库
                val entities = response.data.map { user ->
                    UserEntity(user.id, user.name, user.email, user.avatar)
                }
                userDao.insertUsers(entities)
                response.data
            } else {
                throw Exception(response.message)
            }
        }
    }

    /**
     * 插入用户
     */
    suspend fun insertUser(user: UserEntity) {
        userDao.insertUser(user)
    }

    /**
     * 更新用户
     */
    suspend fun updateUser(user: UserEntity) {
        userDao.updateUser(user)
    }

    /**
     * 删除用户
     */
    suspend fun deleteUser(user: UserEntity) {
        userDao.deleteUser(user)
    }

    companion object {
        @Volatile
        private var instance: UserRepository? = null

        fun getInstance(): UserRepository {
            return instance ?: synchronized(this) {
                instance ?: UserRepository().also { instance = it }
            }
        }
    }
}
