package com.example.portal.discovery

import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.portal.base.BaseFragment
import com.example.portal.databinding.FragmentDiscoveryBinding

class DiscoveryFragment : BaseFragment<FragmentDiscoveryBinding>() {

    private lateinit var viewModel: DiscoveryViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var swipeRefreshLayout: androidx.swiperefreshlayout.widget.SwipeRefreshLayout

    override fun getLayoutResId(): Int {
        return R.layout.fragment_discovery
    }

    override fun initView() {
        recyclerView = binding.recyclerView
        swipeRefreshLayout = binding.swipeRefreshLayout
        // Set up recycler view adapter
        recyclerView.adapter = DiscoveryAdapter(emptyList())
    }

    override fun loadData() {
        viewModel.loadDiscoveryData()
    }

    override fun observeData() {
        viewModel = ViewModelProvider(this)[DiscoveryViewModel::class.java]
        binding.viewModel = viewModel
        observeBaseViewModel(viewModel)

        viewModel.discoveryData.observe(viewLifecycleOwner) {\ data ->
            (recyclerView.adapter as DiscoveryAdapter).updateData(data)
            swipeRefreshLayout.isRefreshing = false
        }
    }

    override fun refreshData() {
        super.refreshData()
        swipeRefreshLayout.isRefreshing = true
    }

    // Discovery recycler view adapter
    private class DiscoveryAdapter(private var data: List<String>) : RecyclerView.Adapter<DiscoveryAdapter.DiscoveryViewHolder>() {

        inner class DiscoveryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val textView: android.widget.TextView = itemView.findViewById(android.R.id.text1)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DiscoveryViewHolder {
            val view = android.view.LayoutInflater.from(parent.context)
                .inflate(android.R.layout.simple_list_item_1, parent, false)
            return DiscoveryViewHolder(view)
        }

        override fun onBindViewHolder(holder: DiscoveryViewHolder, position: Int) {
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