package com.example.portal.base

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

open class BaseViewModel : ViewModel() {

    // Loading state
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    // Toast message
    private val _toastMessage = MutableLiveData<String>()
    val toastMessage: LiveData<String> = _toastMessage

    /**
     * Show loading dialog
     */
    protected fun showLoading() {
        _isLoading.value = true
    }

    /**
     * Hide loading dialog
     */
    protected fun hideLoading() {
        _isLoading.value = false
    }

    /**
     * Show toast message
     */
    protected fun showToast(message: String) {
        _toastMessage.value = message
    }

    /**
     * Show toast message with resource id
     */
    protected fun showToast(resId: Int) {
        // Note: Context is needed to get string from resId
        // This will be handled in BaseActivity/BaseFragment
    }
}