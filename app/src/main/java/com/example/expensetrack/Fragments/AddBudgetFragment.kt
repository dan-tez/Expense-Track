package com.example.expensetrack.ui.budget

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.expensetrack.DataClass.BudgetRequest
import com.example.expensetrack.ViewModels.BudgetViewModel
import com.example.expensetrack.ViewModels.IncomeViewModel
import com.example.expensetrack.databinding.FragmentAddBudgetBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddBudgetFragment : Fragment() {

    private var _binding: FragmentAddBudgetBinding? = null
    private val binding get() = _binding!!

    private lateinit var budgetViewModel: BudgetViewModel
    private lateinit var incomeViewModel: IncomeViewModel

    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    private val incomeSourceItems = mutableListOf<String>()
    private val incomeIdMap = mutableMapOf<String, Int>()
    private var selectedIncomeId: Int? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddBudgetBinding.inflate(inflater, container, false)

        budgetViewModel = ViewModelProvider(this)[BudgetViewModel::class.java]
        incomeViewModel = ViewModelProvider(this)[IncomeViewModel::class.java]

        setupIncomeDropdown()
        setupDatePickers()
        setupAddBudgetButton()

        return binding.root
    }

    // ✅ Dynamically load income sources from API
    private fun setupIncomeDropdown() {
        val userId = 1 // Replace with logged-in user ID

        incomeViewModel.fetchIncomes(userId) { incomeList ->
            requireActivity().runOnUiThread {
                if (incomeList != null && incomeList.isNotEmpty()) {
                    incomeSourceItems.clear()
                    incomeIdMap.clear()

                    incomeList.forEach {
                        incomeSourceItems.add(it.source)
                        incomeIdMap[it.source] = it.id
                    }

                    val adapter = ArrayAdapter(
                        requireContext(),
                        android.R.layout.simple_dropdown_item_1line,
                        incomeSourceItems
                    )
                    binding.incomeSourceDropdown.setAdapter(adapter)

                    binding.incomeSourceDropdown.setOnItemClickListener { _, _, position, _ ->
                        val selectedSource = incomeSourceItems[position]
                        selectedIncomeId = incomeIdMap[selectedSource]
                        Toast.makeText(requireContext(), "Selected: $selectedSource", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(requireContext(), "No incomes found for this user", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun setupDatePickers() {
        binding.etFromDate.setOnClickListener {
            showDatePicker { date -> binding.etFromDate.setText(date) }
        }

        binding.etToDate.setOnClickListener {
            showDatePicker { date -> binding.etToDate.setText(date) }
        }
    }

    private fun setupAddBudgetButton() {
        binding.btnAddBudget.setOnClickListener {
            val budgetName = binding.etBudgetName.text.toString().trim()
            val amountStr = binding.etBudgetAmount.text.toString().trim()
            val fromDate = binding.etFromDate.text.toString().trim()
            val toDate = binding.etToDate.text.toString().trim()
            val incomeSource = selectedIncomeId
            val userId = 1 // placeholder for logged-in user

            if (budgetName.isEmpty() || amountStr.isEmpty() || fromDate.isEmpty() || toDate.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (incomeSource == null) {
                Toast.makeText(requireContext(), "Please select an income source", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = amountStr.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                Toast.makeText(requireContext(), "Enter a valid amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val budget = BudgetRequest(
                userId = userId,
                name = budgetName,
                totalAmount = amount,
                startDate = fromDate,
                endDate = toDate,
                incomeSource = incomeSource
            )

            budgetViewModel.addBudget(userId, budget) { success ->
                requireActivity().runOnUiThread {
                    if (success) {
                        Toast.makeText(requireContext(), "Budget added successfully", Toast.LENGTH_SHORT).show()
                        clearFields()
                        parentFragmentManager.popBackStack()
                    } else {
                        Toast.makeText(requireContext(), "Failed to add budget", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun showDatePicker(onDatePicked: (String) -> Unit) {
        val calendar = Calendar.getInstance()
        DatePickerDialog(
            requireContext(),
            { _, year, month, dayOfMonth ->
                calendar.set(year, month, dayOfMonth)
                onDatePicked(dateFormatter.format(calendar.time))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    private fun clearFields() {
        binding.etBudgetName.text?.clear()
        binding.etBudgetAmount.text?.clear()
        binding.etFromDate.text?.clear()
        binding.etToDate.text?.clear()
        binding.incomeSourceDropdown.text?.clear()
        selectedIncomeId = null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
