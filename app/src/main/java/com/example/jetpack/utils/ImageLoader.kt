package com.example.jetpack.utils

import android.widget.ImageView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestOptions

/**
 * 图片加载工具类，封装Glide
 */
object ImageLoader {

    private val defaultOptions = RequestOptions()
        .diskCacheStrategy(DiskCacheStrategy.ALL)
        .centerCrop()

    /**
     * 加载图片
     */
    fun load(imageView: ImageView, url: String?) {
        Glide.with(imageView.context)
            .load(url)
            .apply(defaultOptions)
            .into(imageView)
    }

    /**
     * 加载圆形图片
     */
    fun loadCircle(imageView: ImageView, url: String?) {
        Glide.with(imageView.context)
            .load(url)
            .apply(defaultOptions)
            .circleCrop()
            .into(imageView)
    }

    /**
     * 加载图片（带占位图）
     */
    fun load(imageView: ImageView, url: String?, placeholder: Int) {
        Glide.with(imageView.context)
            .load(url)
            .apply(defaultOptions)
            .placeholder(placeholder)
            .error(placeholder)
            .into(imageView)
    }

    /**
     * 加载图片（自定义选项）
     */
    fun load(imageView: ImageView, url: String?, options: RequestOptions) {
        Glide.with(imageView.context)
            .load(url)
            .apply(options)
            .into(imageView)
    }

    /**
     * 清除内存缓存
     */
    fun clearMemoryCache(imageView: ImageView) {
        Glide.get(imageView.context).clearMemory()
    }

    /**
     * 清除磁盘缓存（需要在后台线程执行）
     */
    fun clearDiskCache(imageView: ImageView) {
        Thread {
            Glide.get(imageView.context).clearDiskCache()
        }.start()
    }
}
