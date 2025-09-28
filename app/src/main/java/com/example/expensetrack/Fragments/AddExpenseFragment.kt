package com.example.expensetrack.ui.expense

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.expensetrack.databinding.FragmentAddExpenseBinding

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

        val budgetDropdownAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            budget_dropdown_items
        )
        binding.budgetDropdown.setAdapter(budgetDropdownAdapter)
        binding.budgetDropdown.setOnItemClickListener { _, _, position, _ ->

        }

        val categoryDropdownAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            category_dropdown_items
        )
        binding.categoryDropdown.setAdapter(categoryDropdownAdapter)
        binding.categoryDropdown.setOnItemClickListener { _, _, position, _ ->

        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
