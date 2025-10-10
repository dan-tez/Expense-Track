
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
import com.example.expensetrack.databinding.FragmentAddExpenseBinding
import com.imnotndesh.deloitte_demo_app.screen_popups.SelectionBottomSheetFragment
import java.text.SimpleDateFormat
import java.util.*

class AddExpenseFragment : Fragment() {

    private var _binding: FragmentAddExpenseBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ExpenseViewModel
    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddExpenseBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this).get(ExpenseViewModel::class.java)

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
            val name = binding.expenseNameInput.text.toString()
            val amount = binding.amountInput.text.toString().toDoubleOrNull()
            val details = binding.detailsInput.text.toString()
            val userId = 1
            val budgetId = 1
            val categoryId = 1
            // static for now, you can replace with logged-in user

            if (name.isBlank() || amount == null || details.isBlank()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sdf = SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US)
            val expenseDate = sdf.format(Date())

            val expense = ExpenseRequest(
                amount = amount,
                details = details,
                expenseDate = expenseDate,
                name = name,
                userId = userId,
                budgetId = budgetId,
                categoryId = categoryId
            )

            viewModel.addExpense(userId, expense) { success, message ->
                requireActivity().runOnUiThread {
                    Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                    if (success) {
                        binding.expenseNameInput.text?.clear()
                        binding.amountInput.text?.clear()
                        binding.detailsInput.text?.clear()
                    }
                }
            }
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
