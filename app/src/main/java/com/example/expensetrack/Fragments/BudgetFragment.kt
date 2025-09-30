package com.example.expensetrack.ui.budget

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.DataClass.BudgetItem
import com.example.expensetrack.R
import com.example.expensetrack.databinding.FragmentBudgetBinding
import com.example.yourapp.ui.expenses.ExpenseFilterBottomSheet


class BudgetFragment : Fragment() {

    private var _binding: FragmentBudgetBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: BudgetAdapter

    // Sample data
    private val allItems = listOf(
        BudgetItem(
            name = "Groceries",
            category = "Food & Drink",
            amount = 300,
            spent = 120,
            startDate = "2025-09-01",
            endDate = "2025-09-30",
            iconRes = R.drawable.ic_food_placeholder,
            period = "Monthly",
            limit = 300
        ),
        BudgetItem(
            name = "Transport",
            category = "Travel",
            amount = 150,
            spent = 60,
            startDate = "2025-09-01",
            endDate = "2025-09-07",
            iconRes = R.drawable.ic_food_placeholder,
            period = "Weekly",
            limit = 150
        ),
        BudgetItem(
            name = "Entertainment",
            category = "Leisure",
            amount = 200,
            spent = 90,
            startDate = "2025-09-01",
            endDate = "2025-09-30",
            iconRes = R.drawable.ic_food_placeholder,
            period = "Monthly",
            limit = 200
        ),
        BudgetItem(
            name = "Dining Out",
            category = "Food & Drink",
            amount = 100,
            spent = 40,
            startDate = "2025-09-29",
            endDate = "2025-09-30",
            iconRes = R.drawable.ic_food_placeholder,
            period = "Daily",
            limit = 100
        ),
        BudgetItem(
            name = "Utilities",
            category = "Bills",
            amount = 400,
            spent = 220,
            startDate = "2025-09-01",
            endDate = "2025-09-30",
            iconRes = R.drawable.ic_food_placeholder,
            period = "Monthly",
            limit = 400
        ),
        BudgetItem(
            name = "Fitness",
            category = "Health",
            amount = 80,
            spent = 20,
            startDate = "2025-09-01",
            endDate = "2025-09-07",
            iconRes = R.drawable.ic_food_placeholder,
            period = "Weekly",
            limit = 80
        )
    )


    private var filteredItems = allItems.toMutableList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBudgetBinding.inflate(inflater, container, false)

        setupRecyclerView()
        setupSearch()
        setupClickListeners()

        return binding.root
    }

    private fun setupRecyclerView() {
        adapter = BudgetAdapter(filteredItems)
        binding.recyclerViewBudgets.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewBudgets.adapter = adapter
    }

    private fun setupSearch() {
        binding.etSearchBudget.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                filterBudgets(s.toString())
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun filterBudgets(query: String) {
        filteredItems = if (query.isEmpty()) {
            allItems.toMutableList()
        } else {
            allItems.filter { it.name.contains(query, ignoreCase = true) }.toMutableList()
        }
        adapter.updateList(filteredItems)
    }

    private fun setupClickListeners() {
        // Add budget FAB
        binding.fabAddBudget.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddBudgetFragment())
                .addToBackStack(null)
                .commit()
        }

        // Filter button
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
                    // ✅ Apply filter logic here
                    filteredItems = allItems.filter { item ->
                        val matchesName = name.isNullOrEmpty() || item.category.contains(name, true)
                        val matchesMin = minAmount.isNullOrEmpty() || item.limit >= minAmount.toInt()
                        val matchesMax = maxAmount.isNullOrEmpty() || item.limit <= maxAmount.toInt()
                        matchesName && matchesMin && matchesMax
                    }.toMutableList()

                    adapter.updateList(filteredItems)
                }
            }
            bottomSheet.show(parentFragmentManager, "BudgetFilterBottomSheet")
        }


    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
