package com.example.jetpack.ui

import android.content.Context
import android.view.LayoutInflater
import androidx.lifecycle.Lifecycle
import com.example.jetpack.base.BaseDialog
import com.example.jetpack.databinding.DialogSampleBinding

/**
 * Dialog示例
 */
class SampleDialog(context: Context, override val lifecycle: Lifecycle) : BaseDialog<DialogSampleBinding>(context) {

    override fun getViewBinding(inflater: LayoutInflater): DialogSampleBinding {
        return DialogSampleBinding.inflate(inflater)
    }

    override fun initView() {
        // 初始化视图
        binding.btnConfirm.setOnClickListener {
            dismiss()
        }
    }

    override fun initData() {
        // 初始化数据
    }
}
