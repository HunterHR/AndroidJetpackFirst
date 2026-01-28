package com.example.jetpack.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * ViewModel基类，封装协程异常处理
 */
abstract class BaseViewModel : ViewModel() {

    /**
     * 协程异常处理器
     */
    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        handleException(throwable)
    }

    /**
     * 启动协程
     */
    protected fun launchIO(block: suspend CoroutineScope.() -> Unit) {
        viewModelScope.launch(exceptionHandler, block = block)
    }

    /**
     * 处理异常
     */
    protected open fun handleException(throwable: Throwable) {
        throwable.printStackTrace()
    }
}
