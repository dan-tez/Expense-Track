package com.example.yourapp.ui.expenses

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.expensetrack.databinding.FragmentExpensesFilterBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.text.SimpleDateFormat
import java.util.*

class ExpenseFilterBottomSheet : BottomSheetDialogFragment() {

    private var _binding: FragmentExpensesFilterBinding? = null
    private val binding get() = _binding!!

    private var onFilterApplied: ((String?, String?, String?, String?) -> Unit)? = null


    fun setOnFilterAppliedListener(listener: (String?, String?, String?, String?) -> Unit) {
        onFilterApplied = listener
    }

    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    // 👇 Callback interface
    interface OnFilterAppliedListener {
        fun onFilterApplied(
            budget: String?,
            category: String?,
            fromDate: String?,
            toDate: String?,
            minAmount: String?,
            maxAmount: String?
        )
    }

    var filterListener: OnFilterAppliedListener? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExpensesFilterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupDropdowns()
        setupDatePickers()
        setupButtons()
    }

    private fun setupDropdowns() {
        val budgets = listOf("Monthly Budget", "Travel Budget", "Food Budget", "Savings")
        val categories = listOf("Food", "Transport", "Bills", "Entertainment", "Others")

        binding.etBudgetFilter.setAdapter(
            ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, budgets)
        )

        binding.etCategoryFilter.setAdapter(
            ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, categories)
        )
    }

    private fun setupDatePickers() {
        binding.etFromDateFilter.setOnClickListener { showDatePicker { date -> binding.etFromDateFilter.setText(date) } }
        binding.etToDateFilter.setOnClickListener { showDatePicker { date -> binding.etToDateFilter.setText(date) } }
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

    private fun setupButtons() {
        binding.btnResetFilters.setOnClickListener {
            binding.etBudgetFilter.text?.clear()
            binding.etCategoryFilter.text?.clear()
            binding.etFromDateFilter.text?.clear()
            binding.etToDateFilter.text?.clear()
            binding.etMinAmountFilter.text?.clear()
            binding.etMaxAmountFilter.text?.clear()
        }

        binding.btnApplyFilters.setOnClickListener {
            val selectedBudget = binding.etBudgetFilter.text?.toString()
            val selectedCategory = binding.etCategoryFilter.text?.toString()
            val fromDate = binding.etFromDateFilter.text?.toString()
            val toDate = binding.etToDateFilter.text?.toString()
            val minAmount = binding.etMinAmountFilter.text?.toString()
            val maxAmount = binding.etMaxAmountFilter.text?.toString()

            // ✅ Send filters back
            filterListener?.onFilterApplied(
                selectedBudget,
                selectedCategory,
                fromDate,
                toDate,
                minAmount,
                maxAmount
            )

            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
