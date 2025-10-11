package com.example.expensetrack.ui.income

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.DataClass.IncomeResponse
import com.example.expensetrack.R
import com.example.expensetrack.ViewModels.IncomeViewModel
import com.example.expensetrack.databinding.FragmentIncomesBinding
import java.text.SimpleDateFormat
import java.util.*

class IncomeFragment : Fragment() {

    private var _binding: FragmentIncomesBinding? = null
    private val binding get() = _binding!!

    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    private lateinit var viewModel: IncomeViewModel

    private lateinit var incomeAdapter: IncomeAdapter

    private val incomeList = mutableListOf<IncomeResponse>()

    private val userId = 1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIncomesBinding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(this).get(IncomeViewModel::class.java)

        setupUI()
        setupObservers()

        viewModel.fetchIncomes(userId) { incomeList ->
            if (incomeList != null) {
                // ✅ handle fetched list
            } else {
                Toast.makeText(requireContext(), "Failed to load incomes", Toast.LENGTH_SHORT).show()
            }
        }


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


    @SuppressLint("NotifyDataSetChanged")
    private fun setupObservers() {
        viewModel.incomes.observe(viewLifecycleOwner) { incomes ->
            incomeList.clear()
            incomeList.addAll(incomes)
            incomeAdapter.notifyDataSetChanged()
        }

        viewModel.statusMessage.observe(viewLifecycleOwner) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()

            }
        }
    }

    private fun applyFilters(
        source: String?,
        fromDate: String?,
        toDate: String?,
        minAmount: String?
    ) {
        // Create a mutable copy of the original list
        val filteredList = incomeList.toMutableList()

        // Apply filters sequentially using removeIf (modifies list in place)
        if (!source.isNullOrEmpty()) {
            filteredList.removeIf { !it.source.contains(source, ignoreCase = true) }
        }

        if (!fromDate.isNullOrEmpty()) {
            filteredList.removeIf { it.dateReceived < fromDate }
        }

        if (!toDate.isNullOrEmpty()) {
            filteredList.removeIf { it.dateReceived > toDate }
        }

        if (!minAmount.isNullOrEmpty()) {
            val minValue = minAmount.toDoubleOrNull() ?: 0.0
            filteredList.removeIf { it.amount < minValue }
        }

        // Update RecyclerView adapter
        incomeAdapter.updateList(filteredList)
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
