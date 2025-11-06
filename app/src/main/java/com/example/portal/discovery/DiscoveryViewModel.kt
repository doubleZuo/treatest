package com.example.portal.discovery

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.portal.base.BaseViewModel

class DiscoveryViewModel : BaseViewModel() {

    private val _discoveryData = MutableLiveData<List<String>>()
    val discoveryData: LiveData<List<String>> = _discoveryData

    fun loadDiscoveryData() {
        showLoading()
        // Mock data from data layer
        val mockData = listOf(
            "发现内容 1",
            "发现内容 2",
            "发现内容 3",
            "发现内容 4",
            "发现内容 5",
            "发现内容 6",
            "发现内容 7"
        )
        _discoveryData.value = mockData
        hideLoading()
        showToast("发现数据加载完成")
    }
}