package com.example.expensetrack.ui.income

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.DataClass.IncomeItem
import com.example.expensetrack.R
import com.example.expensetrack.databinding.FragmentIncomesBinding
import java.text.SimpleDateFormat
import java.util.*

class IncomeFragment : Fragment() {

    private var _binding: FragmentIncomesBinding? = null
    private val binding get() = _binding!!

    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    private val incomeList = listOf(
        IncomeItem("Salary", "Company XYZ", 3500.0, "2025-09-23"),
        IncomeItem("Freelance Project", "Client ABC", 1200.0, "2025-09-20"),
        IncomeItem("Dividends", "Stock Portfolio", 200.0, "2025-09-15"),
        IncomeItem("Gift", "Friend", 150.0, "2025-09-10"),
        IncomeItem("Bonus", "Company XYZ", 500.0, "2025-09-05"),
    )

    private lateinit var incomeAdapter: IncomeAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIncomesBinding.inflate(inflater, container, false)
        setupUI()
        return binding.root
    }

    private fun setupUI() {
        // Setup RecyclerView
        binding.rvIncomes.layoutManager = LinearLayoutManager(requireContext())
        incomeAdapter = IncomeAdapter(incomeList)
        binding.rvIncomes.adapter = incomeAdapter

        // ✅ Open filter bottom sheet
        binding.btnFilter.setOnClickListener {
            val filterSheet = IncomeFilterBottomSheet()
            filterSheet.filterListener =
                object : IncomeFilterBottomSheet.OnIncomeFilterAppliedListener {
                    override fun onIncomeFilterApplied(
                        source: String?,
                        fromDate: String?,
                        toDate: String?,
                        minAmount: String?
                    ) {
                        applyFilters(source, fromDate, toDate, minAmount)
                    }
                }
            filterSheet.show(parentFragmentManager, "IncomeFilterBottomSheet")
        }

        binding.btnAddIncome.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddIncomeFragment())
                .addToBackStack(null)
                .commit()
        }

    }

    private fun applyFilters(
        source: String?,
        fromDate: String?,
        toDate: String?,
        minAmount: String?
    ) {
        var filteredList = incomeList

        if (!source.isNullOrEmpty()) {
            filteredList =
                filteredList.filter { it.source.contains(source, ignoreCase = true) }
        }

        if (!fromDate.isNullOrEmpty()) {
            filteredList =
                filteredList.filter { it.date >= fromDate }
        }

        if (!toDate.isNullOrEmpty()) {
            filteredList =
                filteredList.filter { it.date <= toDate }
        }

        if (!minAmount.isNullOrEmpty()) {
            filteredList =
                filteredList.filter { it.amount >= (minAmount.toDoubleOrNull() ?: 0.0) }
        }

        incomeAdapter.updateList(filteredList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
