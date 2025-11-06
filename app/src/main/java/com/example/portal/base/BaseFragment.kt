package com.example.portal.base

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer

abstract class BaseFragment<VB : ViewDataBinding> : Fragment() {

    protected lateinit var binding: VB
    private var loadingDialog: View? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DataBindingUtil.inflate(inflater, getLayoutResId(), container, false)
        binding.lifecycleOwner = this
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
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
        Toast.makeText(requireContext(), "Loading...", Toast.LENGTH_SHORT).show()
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
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    /**
     * Observe common LiveData from ViewModel
     */
    protected fun observeBaseViewModel(viewModel: BaseViewModel) {
        viewModel.isLoading.observe(viewLifecycleOwner, Observer {\ isLoading ->
            if (isLoading) {
                showLoading()
            } else {
                hideLoading()
            }
        })

        viewModel.toastMessage.observe(viewLifecycleOwner, Observer {\ message ->
            message?.let {
                showToast(it)
            }
        })
    }

    /**
     * Refresh data (for swipe refresh)
     */
    open fun refreshData() {
        loadData()
    }
}