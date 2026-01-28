package com.example.jetpack.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.jetpack.base.BaseViewModel
import com.example.jetpack.database.UserEntity
import com.example.jetpack.network.NetworkResult
import com.example.jetpack.repository.UserRepository

/**
 * 主ViewModel示例
 */
class MainViewModel : BaseViewModel() {

    private val repository = UserRepository.getInstance()

    private val _users = MutableLiveData<List<UserEntity>>()
    val users: LiveData<List<UserEntity>> = _users

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    /**
     * 加载用户列表
     */
    fun loadUsers() {
        launchIO {
            _loading.postValue(true)
            when (val result = repository.fetchUsersFromNetwork(1)) {
                is NetworkResult.Success -> {
                    // 成功，数据会自动保存到数据库
                }
                is NetworkResult.Error -> {
                    // 处理错误
                }
                else -> {}
            }
            _loading.postValue(false)
        }
    }

    /**
     * 观察本地数据库
     */
    fun observeLocalUsers(): LiveData<List<UserEntity>> {
        return repository.getLocalUsers()
    }
}
