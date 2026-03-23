package com.example.expensetrack.ui.budget

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.DataClass.BudgetCategoryResponse
import com.example.expensetrack.Fragments.AddCategoryFragment
import com.example.expensetrack.R
import com.example.expensetrack.ViewModels.BudgetViewModel
import com.example.expensetrack.databinding.FragmentBudgetDetailsBinding
import com.example.expensetrack.ui.category.CategoryAdapter
import com.example.expensetrack.ui.transactions.RecentExpensesFragment
import java.text.SimpleDateFormat
import java.util.Locale

class BudgetDetailsFragment : Fragment() {

    private var _binding: FragmentBudgetDetailsBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: BudgetViewModel
    private lateinit var categoryAdapter: CategoryAdapter
    private val categories = mutableListOf<BudgetCategoryResponse>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBudgetDetailsBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this).get(BudgetViewModel::class.java)

        // Setup RecyclerView for categories
        setupCategoryRecyclerView()

        val budgetId = arguments?.getInt("budgetId") ?: -1

        // Fetch budget details
        viewModel.fetchBudgetDetails(budgetId) { budget ->
            requireActivity().runOnUiThread {
                if (budget != null) {
                    binding.tvBudgetName.text = budget.name
                    binding.tvBudgetAmount.text = "₦${budget.totalAmount}"
                    binding.tvBudgetStatus.text = budget.status ?: "Unknown"
                    binding.tvIncomeId.text = budget.incomeSource?.toString() ?: "None"

                    val budgetDateParser = SimpleDateFormat(
                        "EEE, dd MMM yyyy HH:mm:ss z",
                        Locale.ENGLISH
                    )

                    val budgetDisplayFormatter = SimpleDateFormat(
                        "EEEE dd MMMM yyyy",
                        Locale.ENGLISH
                    )

                    fun formatBudgetDate(rawDate: String?): String =
                        try {
                            rawDate?.let {
                                budgetDisplayFormatter.format(budgetDateParser.parse(it))
                            } ?: "N/A"
                        } catch (e: Exception) {
                            "N/A"
                        }

                    binding.tvStartDate.text = formatBudgetDate(budget.startDate)
                    binding.tvEndDate.text = formatBudgetDate(budget.endDate)
                    binding.tvCreatedAt.text = formatBudgetDate(budget.createdAt)
                } else {
                    binding.tvBudgetName.text = "Budget not found"
                }
            }
        }

        // Fetch budget categories
        viewModel.fetchCategories(budgetId) { categoryList ->
            requireActivity().runOnUiThread {
                categories.clear()
                categories.addAll(categoryList ?: emptyList()) // avoid null
                categoryAdapter.updateList(categories)
            }
        }


        // Close button
        binding.btnClose.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // FAB to add category
        binding.fabAdd.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddCategoryFragment(budgetId))
                .addToBackStack(null)
                .commit()
        }

        binding.btnAddCategories.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddCategoryFragment(budgetId))
                .addToBackStack(null)
                .commit()
        }

        return binding.root
    }

    private fun setupCategoryRecyclerView() {
        categoryAdapter = CategoryAdapter(categories) { selectedCategory ->
            val fragment = RecentExpensesFragment().apply {
                arguments = Bundle().apply {
                    putInt("categoryId", selectedCategory.id)
                }
            }
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .addToBackStack(null)
                    .commit()
        }
        binding.rvCategories.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = categoryAdapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
