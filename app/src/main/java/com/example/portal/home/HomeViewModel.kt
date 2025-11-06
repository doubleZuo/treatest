package com.example.portal.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.portal.base.BaseViewModel

class HomeViewModel : BaseViewModel() {

    private val _homeData = MutableLiveData<List<String>>()
    val homeData: LiveData<List<String>> = _homeData

    fun loadHomeData() {
        showLoading()
        // Mock data from data layer
        val mockData = listOf(
            "首页内容 1",
            "首页内容 2",
            "首页内容 3",
            "首页内容 4",
            "首页内容 5"
        )
        _homeData.value = mockData
        hideLoading()
        showToast("首页数据加载完成")
    }
}