package com.example.expensetrack.ui.expense

import ExpenseRequest
import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.expensetrack.ViewModels.BudgetViewModel
import com.example.expensetrack.ViewModels.CategoryViewModel
import com.example.expensetrack.databinding.FragmentAddExpenseBinding
import com.imnotndesh.deloitte_demo_app.screen_popups.SelectionBottomSheetFragment
import java.text.SimpleDateFormat
import java.util.*

class AddExpenseFragment : Fragment() {

    private var _binding: FragmentAddExpenseBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ExpenseViewModel
    private lateinit var budgetViewModel: BudgetViewModel
    private lateinit var categoryViewModel: CategoryViewModel

    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    // Hold selected IDs
    private var selectedBudgetId: Int? = null
    private var selectedCategoryId: Int? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddExpenseBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this)[ExpenseViewModel::class.java]

        setupUI()
        setupDropdowns()
        return binding.root
    }

    private fun setupUI() {
        binding.etDate.setOnClickListener {
            showDatePicker { selectedDate ->
                binding.etDate.setText(selectedDate)
            }
        }

        binding.btnAddExpense.setOnClickListener {
            val name = binding.expenseNameInput.text.toString().trim()
            val amount = binding.amountInput.text.toString().toDoubleOrNull()
            val details = binding.detailsInput.text.toString().trim()
            val userId = 1 // replace with actual logged-in user ID

            // Validation
            if (name.isBlank() || amount == null || details.isBlank()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedBudgetId == null) {
                Toast.makeText(requireContext(), "Please select a budget", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (selectedCategoryId == null) {
                Toast.makeText(requireContext(), "Please select a category", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Format date
            val sdf = SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US)
            val expenseDate = sdf.format(Date())

            // ✅ Create ExpenseRequest with correct IDs
            val expense = ExpenseRequest(
                amount = amount,
                details = details,
                expenseDate = expenseDate,
                name = name,
                userId = userId,
                budgetId = selectedBudgetId!!,
                categoryId = selectedCategoryId!!
            )

            // Submit expense
            viewModel.addExpense(userId, expense) { success, message ->
                requireActivity().runOnUiThread {
                    Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                    if (success) {
                        clearForm()
                    }
                }
            }
        }
    }

    private fun setupDropdowns() {
        val userId = 1 // Replace with actual logged-in user ID
        budgetViewModel = ViewModelProvider(this)[BudgetViewModel::class.java]
        categoryViewModel = ViewModelProvider(this)[CategoryViewModel::class.java]

        // 🟩 Budget Dropdown
        binding.budgetDropdown.setOnClickListener {
            budgetViewModel.fetchBudgets(userId) { budgetList ->
                if (!budgetList.isNullOrEmpty()) {
                    val names = budgetList.map { it.name }
                    SelectionBottomSheetFragment().apply {
                        title = "Select Budget"
                        hint = "Search budgets"
                        items = names
                        onItemSelected = { selected ->
                            binding.budgetDropdown.setText(selected)
                            val selectedBudget = budgetList.find { it.name == selected }
                            selectedBudgetId = selectedBudget?.id
                            binding.categoryDropdown.text = null
                            selectedCategoryId = null
                        }
                    }.show(childFragmentManager, "BudgetSheet")
                } else {
                    Toast.makeText(requireContext(), "No budgets found", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 🟦 Category Dropdown
        binding.categoryDropdown.setOnClickListener {
            val budgetId = selectedBudgetId
            if (budgetId == null) {
                Toast.makeText(requireContext(), "Select a budget first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            categoryViewModel.fetchCategories(budgetId) { categoryList ->
                if (!categoryList.isNullOrEmpty()) {
                    val names = categoryList.map { it.name }
                    SelectionBottomSheetFragment().apply {
                        title = "Select Category"
                        hint = "Search categories"
                        items = names
                        onItemSelected = { selected ->
                            binding.categoryDropdown.setText(selected)
                            val selectedCategory = categoryList.find { it.name == selected }
                            selectedCategoryId = selectedCategory?.id
                        }
                    }.show(childFragmentManager, "CategorySheet")
                } else {
                    Toast.makeText(requireContext(), "No categories found", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun showDatePicker(onDatePicked: (String) -> Unit) {
        val calendar = Calendar.getInstance()
        val dialog = DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                calendar.set(year, month, dayOfMonth)
                onDatePicked(dateFormatter.format(calendar.time))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
        dialog.show()
    }

    private fun clearForm() {
        binding.expenseNameInput.text?.clear()
        binding.amountInput.text?.clear()
        binding.detailsInput.text?.clear()
        binding.budgetDropdown.text = null
        binding.categoryDropdown.text = null
        selectedBudgetId = null
        selectedCategoryId = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
