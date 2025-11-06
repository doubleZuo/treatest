package com.example.portal.base

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.lifecycle.Observer

abstract class BaseActivity<VB : ViewDataBinding> : AppCompatActivity() {

    protected lateinit var binding: VB
    private var loadingDialog: View? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, getLayoutResId())
        binding.lifecycleOwner = this
        initView()
        loadData()
        observeData()
    }

    /**
     * Get layout resource id
     */
    abstract fun getLayoutResId(): Int

    /**
     * Initialize view components
     */
    abstract fun initView()

    /**
     * Load initial data
     */
    abstract fun loadData()

    /**
     * Observe LiveData from ViewModel
     */
    abstract fun observeData()

    /**
     * Show loading dialog
     */
    protected fun showLoading() {
        // TODO: Implement loading dialog
        Toast.makeText(this, "Loading...", Toast.LENGTH_SHORT).show()
    }

    /**
     * Hide loading dialog
     */
    protected fun hideLoading() {
        // TODO: Implement loading dialog
    }

    /**
     * Show toast message
     */
    protected fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    /**
     * Observe common LiveData from ViewModel
     */
    protected fun observeBaseViewModel(viewModel: BaseViewModel) {
        viewModel.isLoading.observe(this, Observer {\ isLoading ->
            if (isLoading) {
                showLoading()
            } else {
                hideLoading()
            }
        })

        viewModel.toastMessage.observe(this, Observer {\ message ->
            message?.let {
                showToast(it)
            }
        })
    }
}