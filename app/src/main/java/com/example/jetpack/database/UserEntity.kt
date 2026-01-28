package com.example.jetpack.database

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 用户实体类示例
 */
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val email: String,
    val avatar: String
)
