package com.example.jetpack.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.example.jetpack.base.BaseFragment
import com.example.jetpack.databinding.FragmentMainBinding

/**
 * 主Fragment示例
 */
class MainFragment : BaseFragment<FragmentMainBinding>() {

    private val viewModel: MainViewModel by viewModels()

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentMainBinding {
        return FragmentMainBinding.inflate(inflater, container, false)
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
        viewModel.users.observe(viewLifecycleOwner) { users ->
            // 更新UI
        }
        
        viewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            // 显示/隐藏加载状态
        }
    }
}
