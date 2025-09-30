package com.example.expensetrack.ui.income

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.expensetrack.databinding.FragmentIncomeFilterBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.text.SimpleDateFormat
import java.util.*

class IncomeFilterBottomSheet : BottomSheetDialogFragment() {

    private var _binding: FragmentIncomeFilterBinding? = null
    private val binding get() = _binding!!

    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    // Callback interface
    interface OnIncomeFilterAppliedListener {
        fun onIncomeFilterApplied(
            source: String?,
            fromDate: String?,
            toDate: String?,
            minAmount: String?
        )
    }

    var filterListener: OnIncomeFilterAppliedListener? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIncomeFilterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupDatePickers()
        setupButtons()
    }

    private fun setupDatePickers() {
        binding.etIncomeFromDateFilter.setOnClickListener {
            showDatePicker { date -> binding.etIncomeFromDateFilter.setText(date) }
        }
        binding.etIncomeToDateFilter.setOnClickListener {
            showDatePicker { date -> binding.etIncomeToDateFilter.setText(date) }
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

    private fun setupButtons() {
        binding.btnResetIncomeFilters.setOnClickListener {
            binding.etIncomeSourceFilter.text?.clear()
            binding.etIncomeFromDateFilter.text?.clear()
            binding.etIncomeToDateFilter.text?.clear()
            binding.etIncomeAmountFilter.text?.clear()
        }

        binding.btnApplyIncomeFilters.setOnClickListener {
            val source = binding.etIncomeSourceFilter.text?.toString()
            val fromDate = binding.etIncomeFromDateFilter.text?.toString()
            val toDate = binding.etIncomeToDateFilter.text?.toString()
            val minAmount = binding.etIncomeAmountFilter.text?.toString()

            filterListener?.onIncomeFilterApplied(
                source,
                fromDate,
                toDate,
                minAmount
            )

            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
