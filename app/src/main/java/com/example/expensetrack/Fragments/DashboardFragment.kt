package com.example.expensetrack.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.expensetrack.databinding.FragmentDashboardBinding
import com.google.android.material.tabs.TabLayout

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    // Enum to represent chart periods
    enum class ChartPeriod { DAILY, WEEKLY, MONTHLY }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)

        setupTabs(binding.tabLayoutBarChart)
        setupUI()

        return binding.root
    }

    private fun setupTabs(tabLayout: TabLayout) {
        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                val period = when (tab.position) {
                    0 -> ChartPeriod.DAILY
                    1 -> ChartPeriod.WEEKLY
                    2 -> ChartPeriod.MONTHLY
                    else -> ChartPeriod.DAILY
                }
                showChart(period)
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })
        tabLayout.getTabAt(0)?.select() // default tab
    }

    private fun setupUI() {
        binding.monthTotalExpense.text = "$1,250.00"
        showChart(ChartPeriod.DAILY) // default chart
    }

    // Single function to handle chart updates
    private fun showChart(period: ChartPeriod) {
        when (period) {
            ChartPeriod.DAILY -> {
                // Update your bar chart for daily
            }
            ChartPeriod.WEEKLY -> {
                // Update your bar chart for weekly
            }
            ChartPeriod.MONTHLY -> {
                // Update your bar chart for monthly
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
