# Android Jetpack 基础框架

这是一个基于 Android Jetpack 组件构建的基础框架，提供了完整的架构支持和常用功能封装。

## 框架特性

### 1. 生命周期管理
- **BaseActivity**: Activity 基类，集成 ViewBinding 和生命周期日志
- **BaseFragment**: Fragment 基类，自动管理 ViewBinding 生命周期
- **BaseDialog**: Dialog 基类，实现 LifecycleOwner 接口
- **LifecycleLogger**: 生命周期日志工具，方便调试

### 2. 网络层封装
- **RetrofitClient**: Retrofit 客户端封装，支持日志拦截
- **ApiService**: API 接口定义示例
- **NetworkResult**: 网络请求结果封装（Success/Error/Loading）
- **safeApiCall**: 安全的网络请求扩展函数

### 3. 数据库层封装
- **AppDatabase**: Room 数据库封装
- **UserDao**: 数据访问对象示例
- **UserEntity**: 数据实体类示例

### 4. 图片加载
- **ImageLoader**: Glide 图片加载工具类
  - 支持普通加载、圆形图片、占位图
  - 支持自定义加载选项
  - 支持缓存管理

### 5. 数据仓库层
- **UserRepository**: 数据仓库示例，统一管理本地和远程数据源
- 实现单例模式，避免重复创建

### 6. MVVM 架构
- **BaseViewModel**: ViewModel 基类，封装协程异常处理
- **MainViewModel**: ViewModel 示例
- 使用 LiveData 进行数据观察

## 项目结构

```
com.example.jetpack/
├── base/              # 基础封装类
│   ├── BaseApplication.kt
│   ├── BaseActivity.kt
│   ├── BaseFragment.kt
│   ├── BaseDialog.kt
│   └── BaseViewModel.kt
├── network/           # 网络层
│   ├── RetrofitClient.kt
│   ├── ApiService.kt
│   └── NetworkResult.kt
├── database/          # 数据库层
│   ├── AppDatabase.kt
│   ├── UserDao.kt
│   └── UserEntity.kt
├── repository/        # 数据仓库层
│   └── UserRepository.kt
├── utils/             # 工具类
│   ├── ImageLoader.kt
│   └── LifecycleLogger.kt
└── ui/                # UI层示例
    ├── MainActivity.kt
    ├── MainFragment.kt
    ├── MainViewModel.kt
    └── SampleDialog.kt
```

## 使用示例

### Activity 使用
```kotlin
class MainActivity : BaseActivity<ActivityMainBinding>() {
    private val viewModel: MainViewModel by viewModels()

    override fun getViewBinding(): ActivityMainBinding {
        return ActivityMainBinding.inflate(layoutInflater)
    }

    override fun initView() {
        // 初始化视图
    }

    override fun initData() {
        viewModel.loadUsers()
    }

    override fun initObserver() {
        viewModel.users.observe(this) { users ->
            // 更新UI
        }
    }
}
```

### Fragment 使用
```kotlin
class MainFragment : BaseFragment<FragmentMainBinding>() {
    private val viewModel: MainViewModel by viewModels()

    override fun getViewBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentMainBinding {
        return FragmentMainBinding.inflate(inflater, container, false)
    }

    override fun initObserver() {
        viewModel.users.observe(viewLifecycleOwner) { users ->
            // 更新UI
        }
    }
}
```

### 图片加载
```kotlin
// 普通加载
ImageLoader.load(imageView, imageUrl)

// 圆形图片
ImageLoader.loadCircle(imageView, avatarUrl)

// 带占位图
ImageLoader.load(imageView, imageUrl, R.drawable.placeholder)
```

### 网络请求
```kotlin
class MainViewModel : BaseViewModel() {
    fun loadUsers() {
        launchIO {
            when (val result = repository.fetchUsersFromNetwork(1)) {
                is NetworkResult.Success -> {
                    // 处理成功
                }
                is NetworkResult.Error -> {
                    // 处理错误
                }
                else -> {}
            }
        }
    }
}
```

## 依赖库

- Kotlin Coroutines: 协程支持
- Lifecycle: 生命周期管理
- ViewModel & LiveData: MVVM 架构
- Room: 本地数据库
- Retrofit: 网络请求
- Glide: 图片加载
- Navigation: 导航组件

## 注意事项

1. 所有 Activity 继承 `BaseActivity`
2. 所有 Fragment 继承 `BaseFragment`
3. 所有 ViewModel 继承 `BaseViewModel`
4. 使用 `launchIO` 启动协程，自动处理异常
5. 网络请求使用 `safeApiCall` 包装，返回 `NetworkResult`
6. 图片加载统一使用 `ImageLoader`

## 开始使用

1. 修改 `RetrofitClient` 中的 `BASE_URL`
2. 根据需要定义 API 接口
3. 创建对应的 Entity 和 Dao
4. 在 Repository 中实现数据逻辑
5. 在 ViewModel 中调用 Repository
6. 在 Activity/Fragment 中观察数据变化
