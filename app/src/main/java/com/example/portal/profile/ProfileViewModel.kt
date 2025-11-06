package com.example.portal.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.portal.base.BaseViewModel

class ProfileViewModel : BaseViewModel() {

    private val _profileData = MutableLiveData<List<String>>()
    val profileData: LiveData<List<String>> = _profileData

    fun loadProfileData() {
        showLoading()
        // Mock data from data layer
        val mockData = listOf(
            "个人信息",
            "设置",
            "关于我们",
            "帮助中心",
            "退出登录"
        )
        _profileData.value = mockData
        hideLoading()
        showToast("个人中心数据加载完成")
    }
}