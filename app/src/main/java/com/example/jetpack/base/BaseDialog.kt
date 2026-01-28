package com.example.jetpack.base

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.viewbinding.ViewBinding

/**
 * Dialog基类，封装生命周期管理和ViewBinding
 */
abstract class BaseDialog<VB : ViewBinding>(context: Context) : Dialog(context), LifecycleOwner, LifecycleEventObserver {

    protected lateinit var binding: VB
    private val lifecycleRegistry = LifecycleRegistry(this)
    private val TAG = this::class.java.simpleName

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = getViewBinding(LayoutInflater.from(context))
        setContentView(binding.root)
        
        // 注册生命周期观察者
        lifecycle.addObserver(this)
        lifecycleRegistry.currentState = Lifecycle.State.CREATED
        
        Log.d(TAG, "onCreate")
        initView()
        initData()
    }

    /**
     * 获取ViewBinding实例
     */
    abstract fun getViewBinding(inflater: LayoutInflater): VB

    /**
     * 初始化视图
     */
    protected open fun initView() {}

    /**
     * 初始化数据
     */
    protected open fun initData() {}

    override fun show() {
        super.show()
        lifecycleRegistry.currentState = Lifecycle.State.STARTED
        lifecycleRegistry.currentState = Lifecycle.State.RESUMED
        Log.d(TAG, "show")
    }

    override fun dismiss() {
        lifecycleRegistry.currentState = Lifecycle.State.STARTED
        lifecycleRegistry.currentState = Lifecycle.State.CREATED
        super.dismiss()
        Log.d(TAG, "dismiss")
    }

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

//    fun getLifecycle(): Lifecycle = lifecycleRegistry
}
