package com.example.jetpack.base

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.viewbinding.ViewBinding

/**
 * Activity基类，封装生命周期管理和ViewBinding
 */
abstract class BaseActivity<VB : ViewBinding> : AppCompatActivity(), LifecycleEventObserver {

    protected lateinit var binding: VB
    private val TAG = this::class.java.simpleName

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = getViewBinding()
        setContentView(binding.root)
        
        // 注册生命周期观察者
        lifecycle.addObserver(this)
        
        Log.d(TAG, "onCreate")
        initView()
        initData()
        initObserver()
    }

    /**
     * 获取ViewBinding实例
     */
    abstract fun getViewBinding(): VB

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

    override fun onDestroy() {
        super.onDestroy()
        lifecycle.removeObserver(this)
    }
}
