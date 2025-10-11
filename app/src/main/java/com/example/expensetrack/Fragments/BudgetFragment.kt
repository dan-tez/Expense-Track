package com.example.expensetrack.ui.budget

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.DataClass.BudgetResponse
import com.example.expensetrack.R
import com.example.expensetrack.ViewModels.BudgetViewModel
import com.example.expensetrack.databinding.FragmentBudgetBinding

class BudgetFragment : Fragment() {

    // View binding for accessing layout views
    private var _binding: FragmentBudgetBinding? = null
    private val binding get() = _binding!!

    // RecyclerView adapter
    private lateinit var adapter: BudgetAdapter

    // ViewModel for budget data
    private lateinit var viewModel: BudgetViewModel

    // Lists for all and filtered budgets
    private val budgets = mutableListOf<BudgetResponse>()
    private var filteredItems = mutableListOf<BudgetResponse>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBudgetBinding.inflate(inflater, container, false)

        // Initialize ViewModel
        viewModel = ViewModelProvider(this).get(BudgetViewModel::class.java)

        // Set up UI components
        setupRecyclerView()
        setupSearch()
        setupClickListeners()
        setupObservers()

        // Fetch budgets for the current user (example userId = 1)
        viewModel.fetchBudgets(1) { budgetList ->
            if (budgetList != null) {

            } else {
                Toast.makeText(requireContext(), "Failed to load budgets", Toast.LENGTH_SHORT).show()
            }

        }

        return binding.root
    }

    /**
     * Initialize RecyclerView with adapter and layout manager.
     */
    private fun setupRecyclerView() {
        adapter = BudgetAdapter(filteredItems) { selectedBudget ->
            val fragment = BudgetDetailsFragment().apply {
                arguments = Bundle().apply {
                    putInt("budgetId", selectedBudget.id)
                }
            }
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit()
        }

        binding.recyclerViewBudgets.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewBudgets.adapter = adapter
    }

    /**
     * Observe LiveData from ViewModel and update UI when data changes.
     */
    private fun setupObservers() {
        // Observe budgets list
        viewModel.budgets.observe(viewLifecycleOwner) { newBudgets ->
            budgets.clear()
            budgets.addAll(newBudgets)
            filteredItems = budgets.toMutableList()
            adapter.updateList(filteredItems)
        }

        // Observe status messages from ViewModel
        viewModel.statusMessage.observe(viewLifecycleOwner) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    /**
     * Add text listener to search input to filter budgets dynamically.
     */
    private fun setupSearch() {
        binding.etSearchBudget.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterBudgets(s.toString())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    /**
     * Filter budgets by name or other criteria based on user input.
     */
    private fun filterBudgets(query: String) {
        filteredItems = if (query.isEmpty()) {
            budgets.toMutableList()
        } else {
            budgets.filter { it.name.contains(query, ignoreCase = true) }.toMutableList()
        }
        adapter.updateList(filteredItems)
    }

    /**
     * Setup click listeners for FAB and filter button.
     */
    private fun setupClickListeners() {
        // ➕ Add budget FAB - opens AddBudgetFragment
        binding.fabAddBudget.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddBudgetFragment())
                .addToBackStack(null)
                .commit()
        }

        // 🔍 Filter button - opens BudgetFilterBottomSheet
        binding.btnFilterBudget.setOnClickListener {
            val bottomSheet = BudgetFilterBottomSheet()
            bottomSheet.listener = object : BudgetFilterBottomSheet.OnBudgetFilterApplied {
                override fun onBudgetFilterApplied(
                    name: String?,
                    minAmount: String?,
                    maxAmount: String?,
                    startDate: String?,
                    endDate: String?
                ) {
                    // Apply filter logic
                    filteredItems = budgets.filter { item ->
                        val matchesName = name.isNullOrEmpty() || item.name.contains(name, true)
                        val matchesMin = minAmount.isNullOrEmpty() || item.totalAmount >= minAmount.toDouble()
                        val matchesMax = maxAmount.isNullOrEmpty() || item.totalAmount <= maxAmount.toDouble()
                        matchesName && matchesMin && matchesMax
                    }.toMutableList()

                    adapter.updateList(filteredItems)
                }
            }
            bottomSheet.show(parentFragmentManager, "BudgetFilterBottomSheet")
        }
    }

    /**
     * Clean up binding reference when view is destroyed.
     */
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
