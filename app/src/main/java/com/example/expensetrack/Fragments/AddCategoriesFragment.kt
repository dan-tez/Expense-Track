package com.example.expensetrack.Fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.expensetrack.DataClass.BudgetCategoryRequest
import com.example.expensetrack.R
import com.example.expensetrack.ViewModels.CategoryViewModel
import com.example.expensetrack.databinding.FragmentAddCategoriesBinding

class AddCategoryFragment(private val budgetId: Int) : Fragment() {

    private var _binding: FragmentAddCategoriesBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: CategoryViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddCategoriesBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this).get(CategoryViewModel::class.java)

        setupObservers()
        setupClickListeners()
        //viewModel.fetchCategories(budgetId) // optional: load existing categories

        return binding.root
    }

    private fun setupObservers() {
        viewModel.statusMessage.observe(viewLifecycleOwner) { msg ->
            if (!msg.isNullOrEmpty()) Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
        }

        viewModel.categories.observe(viewLifecycleOwner) { categories ->
            binding.categoryContainer.removeAllViews()
            categories.forEach { category ->
                val tv = TextView(requireContext()).apply {
                    text = "${category.name} - ₦${category.allocatedAmount}"
                    setTextColor(ContextCompat.getColor(requireContext(), R.color.finance_text))
                }
                binding.categoryContainer.addView(tv)
            }
        }
    }

    private fun setupClickListeners() {
        binding.btnAddCategory.setOnClickListener {
            val name = binding.etCategoryName.text.toString().trim()
            val amountStr = binding.etCategoryAmount.text.toString().trim()
            val description = binding.etCategoryDescription.text.toString().trim()

            if (name.isEmpty() || amountStr.isEmpty() || description.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = amountStr.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                Toast.makeText(requireContext(), "Enter a valid amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val request = BudgetCategoryRequest(
                name = name,
                allocatedAmount = amount,
                description = description,
                budgetId = budgetId
            )
            viewModel.addCategory(budgetId, request)

            // Clear fields
            binding.etCategoryName.text?.clear()
            binding.etCategoryAmount.text?.clear()
            binding.etCategoryDescription.text?.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
