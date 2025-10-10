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
import com.example.expensetrack.DataClass.BudgetItem
import com.example.expensetrack.ViewModels.BudgetViewModel
import com.example.expensetrack.databinding.FragmentAddBudgetBinding
import retrofit2.Response.success
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddBudgetFragment : Fragment() {

    private var _binding: FragmentAddBudgetBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: BudgetViewModel
    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    private val incomeSourceItems = listOf("Salary", "Other")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddBudgetBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this)[BudgetViewModel::class.java]

        setupDropdown()
        setupDatePickers()
        setupAddBudgetButton()

        return binding.root
    }

    private fun setupDropdown() {
        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_dropdown_item_1line,
            incomeSourceItems
        )
        binding.incomeSourceDropdown.setAdapter(adapter)

        binding.incomeSourceDropdown.setOnItemClickListener { _, _, position, _ ->
            val selectedSource = incomeSourceItems[position]
            Toast.makeText(requireContext(), "Selected: $selectedSource", Toast.LENGTH_SHORT).show()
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
            val incomeSource = 1
            val userId = 1 // placeholder for logged-in user

            if (budgetName.isEmpty() || amountStr.isEmpty() || fromDate.isEmpty() || toDate.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount = amountStr.toDoubleOrNull()
            if (amount == null || amount <= 0) {
                Toast.makeText(requireContext(), "Enter a valid amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val budget = BudgetItem(
                userId = userId,
                name = budgetName,
                totalAmount = amount,
                startDate = fromDate,
                endDate = toDate,
                incomeSource = incomeSource // optional if your data class supports it
            )

            // ✅ Now call ViewModel with a success callback
            viewModel.addBudget(userId, budget) { success ->
                requireActivity().runOnUiThread {
                    if (success) {
                        Toast.makeText(requireContext(), "Budget added successfully", Toast.LENGTH_SHORT).show()
                        clearFields()
                        parentFragmentManager.popBackStack() // Go back to previous screen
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
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
