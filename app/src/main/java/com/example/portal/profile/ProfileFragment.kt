package com.example.portal.profile

import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.portal.base.BaseFragment
import com.example.portal.databinding.FragmentProfileBinding

class ProfileFragment : BaseFragment<FragmentProfileBinding>() {

    private lateinit var viewModel: ProfileViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var swipeRefreshLayout: androidx.swiperefreshlayout.widget.SwipeRefreshLayout

    override fun getLayoutResId(): Int {
        return R.layout.fragment_profile
    }

    override fun initView() {
        recyclerView = binding.recyclerView
        swipeRefreshLayout = binding.swipeRefreshLayout
        // Set up recycler view adapter
        recyclerView.adapter = ProfileAdapter(emptyList())
    }

    override fun loadData() {
        viewModel.loadProfileData()
    }

    override fun observeData() {
        viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]
        binding.viewModel = viewModel
        observeBaseViewModel(viewModel)

        viewModel.profileData.observe(viewLifecycleOwner) {\ data ->
            (recyclerView.adapter as ProfileAdapter).updateData(data)
            swipeRefreshLayout.isRefreshing = false
        }
    }

    override fun refreshData() {
        super.refreshData()
        swipeRefreshLayout.isRefreshing = true
    }

    // Profile recycler view adapter
    private class ProfileAdapter(private var data: List<String>) : RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder>() {

        inner class ProfileViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val textView: android.widget.TextView = itemView.findViewById(android.R.id.text1)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
            val view = android.view.LayoutInflater.from(parent.context)
                .inflate(android.R.layout.simple_list_item_1, parent, false)
            return ProfileViewHolder(view)
        }

        override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
            holder.textView.text = data[position]
        }

        override fun getItemCount(): Int {
            return data.size
        }

        fun updateData(newData: List<String>) {
            data = newData
            notifyDataSetChanged()
        }
    }
}