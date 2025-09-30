package com.example.expensetrack.ui.transactions

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.DataClass.TransactionItem
import com.example.expensetrack.R
import com.example.expensetrack.databinding.FragmentRececentExpensesBinding
import com.example.expensetrack.ui.expense.AddExpenseFragment
import com.example.yourapp.ui.expenses.ExpenseFilterBottomSheet

class RecentExpensesFragment : Fragment() {

    private var _binding: FragmentRececentExpensesBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: RecentExpensesAdapter

    private val allTransactions = listOf(
        TransactionItem(
            name = "Fresh Foods Market",
            category = "Groceries",
            amount = -45.20,
            date = "2025-09-28",
            notes = "Weekly vegetable shopping",
            budget = "Household Budget"
        ),
        TransactionItem(
            name = "Uber Ride",
            category = "Transport",
            amount = -12.50,
            date = "2025-09-27",
            notes = "Ride to airport",
            budget = "Travel Budget"
        ),
        TransactionItem(
            name = "Salary",
            category = "Income",
            amount = 2500.00,
            date = "2025-09-25",
            notes = "September salary",
            budget = null
        )
    )

    // Track filtered list
    private var filteredTransactions: List<TransactionItem> = allTransactions

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRececentExpensesBinding.inflate(inflater, container, false)

        setupRecyclerView()
        setupSearch()
        setupClickListeners()

        return binding.root
    }

    private fun setupRecyclerView() {
        adapter = RecentExpensesAdapter(allTransactions)
        binding.rvTransactions.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTransactions.adapter = adapter
    }

    private fun setupSearch() {
        binding.inputSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().lowercase()
                val searched = filteredTransactions.filter {
                    it.name.lowercase().contains(query) ||
                            it.category.lowercase().contains(query) ||
                            (it.budget?.lowercase()?.contains(query) == true)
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
                    (item.budget?.equals(budget, ignoreCase = true) == true)

            val matchesCategory = category.isNullOrEmpty() ||
                    item.category.equals(category, ignoreCase = true)

            val matchesFromDate = fromDate.isNullOrEmpty() || item.date >= fromDate
            val matchesToDate = toDate.isNullOrEmpty() || item.date <= toDate

            val matchesMinAmount = minAmount.isNullOrEmpty() || item.amount >= (minAmount.toDoubleOrNull() ?: Double.MIN_VALUE)
            val matchesMaxAmount = maxAmount.isNullOrEmpty() || item.amount <= (maxAmount.toDoubleOrNull() ?: Double.MAX_VALUE)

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
