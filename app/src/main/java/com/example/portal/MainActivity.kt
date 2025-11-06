package com.example.portal

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.portal.base.BaseActivity
import com.example.portal.databinding.ActivityMainBinding
import com.example.portal.discovery.DiscoveryFragment
import com.example.portal.home.HomeFragment
import com.example.portal.profile.ProfileFragment
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : BaseActivity<ActivityMainBinding>() {

    private val fragments = listOf(
        HomeFragment(),
        DiscoveryFragment(),
        ProfileFragment()
    )

    private val tabTitles = listOf(
        "首页",
        "发现",
        "我的"
    )

    override fun getLayoutResId(): Int {
        return R.layout.activity_main
    }

    override fun initView() {
        // Set up ViewPager2
        binding.viewPager.adapter = object : FragmentStateAdapter(this) {
            override fun getItemCount(): Int {
                return fragments.size
            }

            override fun createFragment(position: Int): Fragment {
                return fragments[position]
            }
        }

        // Set up TabLayout with ViewPager2
        TabLayoutMediator(binding.tabLayout, binding.viewPager) {\ tab, position ->
            tab.text = tabTitles[position]
        }.attach()
    }

    override fun loadData() {
        // MainActivity doesn't need to load data directly
    }

    override fun observeData() {
        // MainActivity doesn't need to observe data directly
    }
}