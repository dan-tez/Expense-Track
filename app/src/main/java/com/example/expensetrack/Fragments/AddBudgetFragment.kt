package com.example.expensetrack.ui.budget

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.expensetrack.databinding.FragmentAddBudgetBinding

class AddBudgetFragment : Fragment() {

    private var _binding: FragmentAddBudgetBinding? = null
    private val binding get() = _binding!!

    val income_source_dropdown_items = listOf("salary","other")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddBudgetBinding.inflate(inflater, container, false)


        setup_dropdown()

        // Add budget button click
        binding.btnAddBudget.setOnClickListener {
            val budgetName = binding.etBudgetName.text.toString().trim()
            val amount = binding.etBudgetAmount.text.toString().trim()
            val fromDate = binding.etFromDate.text.toString().trim()
            val toDate = binding.etToDate.text.toString().trim()

            if (budgetName.isEmpty() || amount.isEmpty() || fromDate.isEmpty() || toDate.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Budget added: $budgetName", Toast.LENGTH_SHORT).show()
                // TODO: Save budget to database or ViewModel
            }
        }

        // Add category button click
        binding.btnAddCategory.setOnClickListener {
            Toast.makeText(requireContext(), "Add Category clicked", Toast.LENGTH_SHORT).show()
            // TODO: Implement category adding logic
        }

        return binding.root
    }

    private fun setup_dropdown() {

        val incomeSourceDropdownAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            income_source_dropdown_items
        )
        binding.incomeSourceDropdown.setAdapter(incomeSourceDropdownAdapter)
        binding.incomeSourceDropdown.setOnItemClickListener { _, _, position, _ ->

        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
