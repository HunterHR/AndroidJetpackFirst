package com.example.jetpack.base

import android.app.Application
import com.example.jetpack.database.AppDatabase
import com.example.jetpack.network.RetrofitClient

class BaseApplication : Application() {

    companion object {
        lateinit var instance: BaseApplication
            private set
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
        
        // 初始化网络客户端
        RetrofitClient.init(this)
        
        // 初始化数据库
        AppDatabase.init(this)
    }
}
