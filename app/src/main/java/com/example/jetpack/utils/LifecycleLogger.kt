package com.example.jetpack.utils

import android.util.Log
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner

/**
 * 生命周期日志工具类
 */
class LifecycleLogger(private val tag: String) : LifecycleEventObserver {

    override fun onStateChanged(source: LifecycleOwner, event: Lifecycle.Event) {
        when (event) {
            Lifecycle.Event.ON_CREATE -> Log.d(tag, "[$tag] onCreate")
            Lifecycle.Event.ON_START -> Log.d(tag, "[$tag] onStart")
            Lifecycle.Event.ON_RESUME -> Log.d(tag, "[$tag] onResume")
            Lifecycle.Event.ON_PAUSE -> Log.d(tag, "[$tag] onPause")
            Lifecycle.Event.ON_STOP -> Log.d(tag, "[$tag] onStop")
            Lifecycle.Event.ON_DESTROY -> Log.d(tag, "[$tag] onDestroy")
            else -> {}
        }
    }

    companion object {
        /**
         * 为LifecycleOwner添加生命周期日志
         */
        fun attach(lifecycleOwner: LifecycleOwner, tag: String) {
            lifecycleOwner.lifecycle.addObserver(LifecycleLogger(tag))
        }
    }
}
