package com.example.expensetrack.ui.transactions

import ExpenseResponse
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
import com.example.expensetrack.R
import com.example.expensetrack.databinding.FragmentRececentExpensesBinding
import com.example.expensetrack.ui.expense.AddExpenseFragment
import com.example.expensetrack.ui.expense.ExpenseViewModel
import com.example.yourapp.ui.expenses.ExpenseFilterBottomSheet

class RecentExpensesFragment : Fragment() {

    private var _binding: FragmentRececentExpensesBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: RecentExpensesAdapter

    // ViewModel instance (using Kotlin property delegate)
    private lateinit var viewModel: ExpenseViewModel



    // Store all and filtered transactions
    private var allTransactions: List<ExpenseResponse> = emptyList()
    private var filteredTransactions: List<ExpenseResponse> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRececentExpensesBinding.inflate(inflater, container, false)

        viewModel = ViewModelProvider(this).get(ExpenseViewModel::class.java)


        setupRecyclerView()
        setupObservers()
        setupSearch()
        setupClickListeners()

        // Fetch expenses for a specific user (e.g., userId = 1)
        viewModel.fetchExpenses(userId = 1)

        return binding.root
    }

    private fun setupRecyclerView() {
        adapter = RecentExpensesAdapter(emptyList())
        binding.rvTransactions.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTransactions.adapter = adapter
    }

    private fun setupObservers() {
        // Observe expense list from ViewModel
        viewModel.expenses.observe(viewLifecycleOwner) { expenseList ->
            allTransactions = expenseList ?: emptyList()
            filteredTransactions = allTransactions
            adapter.updateData(filteredTransactions)
        }

        // Observe status messages (loading, errors, etc.)
        viewModel.statusMessage.observe(viewLifecycleOwner) { msg ->
            if (!msg.isNullOrEmpty()) {
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun setupSearch() {
        binding.inputSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().lowercase()
                val searched = filteredTransactions.filter {
                    it.name.lowercase().contains(query) ||
                            (it.categoryId?.toString()?.contains(query) == true) ||
                            (it.budgetId?.toString()?.contains(query) == true)
                }
                adapter.updateData(searched)
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun setupClickListeners() {
        // Navigate to Add Expense
        binding.btnAddExpense.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddExpenseFragment())
                .addToBackStack(null)
                .commit()
        }

        // Open filter bottom sheet
        binding.btnFilter.setOnClickListener {
            val bottomSheet = ExpenseFilterBottomSheet()
            bottomSheet.filterListener = object : ExpenseFilterBottomSheet.OnFilterAppliedListener {
                override fun onFilterApplied(
                    budget: String?,
                    category: String?,
                    fromDate: String?,
                    toDate: String?,
                    minAmount: String?,
                    maxAmount: String?
                ) {
                    applyFilters(budget, category, fromDate, toDate, minAmount, maxAmount)
                }
            }
            bottomSheet.show(parentFragmentManager, "ExpenseFilterBottomSheet")
        }
    }

    private fun applyFilters(
        budget: String?,
        category: String?,
        fromDate: String?,
        toDate: String?,
        minAmount: String?,
        maxAmount: String?
    ) {
        filteredTransactions = allTransactions.filter { item ->
            val matchesBudget = budget.isNullOrEmpty() ||
                    (item.budgetId?.toString()?.equals(budget, ignoreCase = true) == true)

            val matchesCategory = category.isNullOrEmpty() ||
                    (item.categoryId?.toString()?.equals(category, ignoreCase = true) == true)

            val matchesFromDate = fromDate.isNullOrEmpty() || item.expenseDate >= fromDate
            val matchesToDate = toDate.isNullOrEmpty() || item.expenseDate <= toDate

            val amount = item.amount
            val matchesMinAmount = minAmount.isNullOrEmpty() || amount >= (minAmount.toDoubleOrNull() ?: Double.MIN_VALUE)
            val matchesMaxAmount = maxAmount.isNullOrEmpty() || amount <= (maxAmount.toDoubleOrNull() ?: Double.MAX_VALUE)

            matchesBudget && matchesCategory && matchesFromDate && matchesToDate && matchesMinAmount && matchesMaxAmount
        }

        adapter.updateData(filteredTransactions)
        Toast.makeText(requireContext(), "Filters applied", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
