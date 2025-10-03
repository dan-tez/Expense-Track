package com.example.expensetrack.ui.budget

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.expensetrack.databinding.FragmentBudgetFilterBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.text.SimpleDateFormat
import java.util.*

class BudgetFilterBottomSheet : BottomSheetDialogFragment() {

    private var _binding: FragmentBudgetFilterBinding? = null
    private val binding get() = _binding!!

    interface OnBudgetFilterApplied {
        fun onBudgetFilterApplied(
            name: String?,
            minAmount: String?,
            maxAmount: String?,
            startDate: String?,
            endDate: String?
        )
    }

    var listener: OnBudgetFilterApplied? = null
    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBudgetFilterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupDatePickers()
        setupButtons()
    }

    private fun setupDatePickers() {
        binding.etStartDateFilter.setOnClickListener { showDatePicker { date -> binding.etStartDateFilter.setText(date) } }
        binding.etEndDateFilter.setOnClickListener { showDatePicker { date -> binding.etEndDateFilter.setText(date) } }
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
            binding.etBudgetNameFilter.text?.clear()
            binding.etStartDateFilter.text?.clear()
            binding.etEndDateFilter.text?.clear()
            binding.etMinAmountFilter.text?.clear()
            binding.etMaxAmountFilter.text?.clear()
        }

        binding.btnApplyFilters.setOnClickListener {
            listener?.onBudgetFilterApplied(
                binding.etBudgetNameFilter.text?.toString(),
                binding.etMinAmountFilter.text?.toString(),
                binding.etMaxAmountFilter.text?.toString(),
                binding.etStartDateFilter.text?.toString(),
                binding.etEndDateFilter.text?.toString()
            )
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
