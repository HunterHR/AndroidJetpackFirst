package com.example.jetpack.ui

import androidx.activity.viewModels
import com.example.jetpack.base.BaseActivity
import com.example.jetpack.databinding.ActivityMainBinding

/**
 * 主Activity示例
 */
class MainActivity : BaseActivity<ActivityMainBinding>() {

    private val viewModel: MainViewModel by viewModels()

    override fun getViewBinding(): ActivityMainBinding {
        return ActivityMainBinding.inflate(layoutInflater)
    }

    override fun initView() {
        // 初始化视图
    }

    override fun initData() {
        // 加载数据
        viewModel.loadUsers()
    }

    override fun initObserver() {
        // 观察数据变化
        viewModel.users.observe(this) { users ->
            // 更新UI
        }
    }
}
