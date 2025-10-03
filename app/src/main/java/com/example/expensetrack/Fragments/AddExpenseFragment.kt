package com.example.expensetrack.ui.expense

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.expensetrack.databinding.FragmentAddExpenseBinding
import com.imnotndesh.deloitte_demo_app.screen_popups.SelectionBottomSheetFragment

class AddExpenseFragment : Fragment() {

    private var _binding: FragmentAddExpenseBinding? = null
    private val binding get() = _binding!!

    val budget_dropdown_items = listOf("Monthly","Weekly")
    val category_dropdown_items = listOf("Monthly","Weekly")

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddExpenseBinding.inflate(inflater, container, false)

        setupUI()
        setupDropdowns()

        return binding.root
    }

    private fun setupUI() {
        // "View Expenses" button in toolbar

        // Add Expense button
        binding.btnAddExpense.setOnClickListener {
            Toast.makeText(requireContext(), "Expense saved!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupDropdowns() {
        binding.budgetDropdown.setOnClickListener {
            SelectionBottomSheetFragment().apply {
                title = "Select Budget"
                hint = "Search budgets"
                items = listOf("Office Supplies", "Travel", "Food", "Miscellaneous")
                onItemSelected = { selected ->
                    binding.budgetDropdown.setText(selected)
                }
            }.show(childFragmentManager, "BudgetSheet")
        }

        binding.categoryDropdown.setOnClickListener {
            SelectionBottomSheetFragment().apply {
                title = "Select Category"
                hint = "Search categories"
                items = listOf("Utilities", "Transport", "Entertainment", "Groceries")
                onItemSelected = { selected ->
                    binding.categoryDropdown.setText(selected)
                }
            }.show(childFragmentManager, "CategorySheet")
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
