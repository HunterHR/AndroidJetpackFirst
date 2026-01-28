package com.example.jetpack.base

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.viewbinding.ViewBinding

/**
 * Fragment基类，封装生命周期管理和ViewBinding
 */
abstract class BaseFragment<VB : ViewBinding> : Fragment(), LifecycleEventObserver {

    private var _binding: VB? = null
    protected val binding get() = _binding!!
    private val TAG = this::class.java.simpleName

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = getViewBinding(inflater, container)
        
        // 注册生命周期观察者
        lifecycle.addObserver(this)
        
        Log.d(TAG, "onCreateView")
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated")
        initView()
        initData()
        initObserver()
    }

    /**
     * 获取ViewBinding实例
     */
    abstract fun getViewBinding(inflater: LayoutInflater, container: ViewGroup?): VB

    /**
     * 初始化视图
     */
    protected open fun initView() {}

    /**
     * 初始化数据
     */
    protected open fun initData() {}

    /**
     * 初始化观察者
     */
    protected open fun initObserver() {}

    override fun onStateChanged(source: LifecycleOwner, event: Lifecycle.Event) {
        when (event) {
            Lifecycle.Event.ON_CREATE -> Log.d(TAG, "Lifecycle: ON_CREATE")
            Lifecycle.Event.ON_START -> Log.d(TAG, "Lifecycle: ON_START")
            Lifecycle.Event.ON_RESUME -> Log.d(TAG, "Lifecycle: ON_RESUME")
            Lifecycle.Event.ON_PAUSE -> Log.d(TAG, "Lifecycle: ON_PAUSE")
            Lifecycle.Event.ON_STOP -> Log.d(TAG, "Lifecycle: ON_STOP")
            Lifecycle.Event.ON_DESTROY -> Log.d(TAG, "Lifecycle: ON_DESTROY")
            else -> {}
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        lifecycle.removeObserver(this)
        _binding = null
        Log.d(TAG, "onDestroyView")
    }
}
