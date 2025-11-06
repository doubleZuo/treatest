package com.example.portal.home

import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.RecyclerView
import com.example.portal.base.BaseFragment
import com.example.portal.databinding.FragmentHomeBinding

class HomeFragment : BaseFragment<FragmentHomeBinding>() {

    private lateinit var viewModel: HomeViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var swipeRefreshLayout: androidx.swiperefreshlayout.widget.SwipeRefreshLayout

    override fun getLayoutResId(): Int {
        return R.layout.fragment_home
    }

    override fun initView() {
        recyclerView = binding.recyclerView
        swipeRefreshLayout = binding.swipeRefreshLayout
        // Set up recycler view adapter
        recyclerView.adapter = HomeAdapter(emptyList())
    }

    override fun loadData() {
        viewModel.loadHomeData()
    }

    override fun observeData() {
        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        binding.viewModel = viewModel
        observeBaseViewModel(viewModel)

        viewModel.homeData.observe(viewLifecycleOwner) {\ data ->
            (recyclerView.adapter as HomeAdapter).updateData(data)
            swipeRefreshLayout.isRefreshing = false
        }
    }

    override fun refreshData() {
        super.refreshData()
        swipeRefreshLayout.isRefreshing = true
    }

    // Home recycler view adapter
    private class HomeAdapter(private var data: List<String>) : RecyclerView.Adapter<HomeAdapter.HomeViewHolder>() {

        inner class HomeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val textView: android.widget.TextView = itemView.findViewById(android.R.id.text1)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HomeViewHolder {
            val view = android.view.LayoutInflater.from(parent.context)
                .inflate(android.R.layout.simple_list_item_1, parent, false)
            return HomeViewHolder(view)
        }

        override fun onBindViewHolder(holder: HomeViewHolder, position: Int) {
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