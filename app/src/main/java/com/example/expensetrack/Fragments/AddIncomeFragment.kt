package com.example.expensetrack.ui.income

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.expensetrack.DataClass.IncomeRequest
import com.example.expensetrack.ViewModels.IncomeViewModel
import com.example.expensetrack.databinding.FragmentAddIncomeBinding
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class AddIncomeFragment : Fragment() {

    private var _binding: FragmentAddIncomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: IncomeViewModel

    private val dateFormatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddIncomeBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this).get(IncomeViewModel::class.java)


        setupUI()

        return binding.root
    }

    private fun setupUI() {
        // Handle Add Income button click
        binding.btnAddIncome.setOnClickListener {
            val name = binding.etIncomeName.text.toString().trim()
            val source = binding.etIncomeSource.text.toString().trim()
            val amount = binding.etIncomeAmount.text.toString().trim()
            val date = binding.etIncomeDate.text.toString().trim()

            if (name.isEmpty() || source.isEmpty() || amount.isEmpty() || date.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            val income = IncomeRequest(
                userId = 1,
                amount = amount.toDouble(),
                name = name,
                source = source,
                notes = "hello",
                dateReceived = date
            )

            viewModel.addIncome(userId = 1, income = income) { success, message ->
                requireActivity().runOnUiThread {
                    Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                    if (success) {
                        binding.etIncomeName.text?.clear()
                        binding.etIncomeSource.text?.clear()
                        binding.etIncomeAmount.text?.clear()
                        binding.etIncomeDate.text?.clear()
                    }
                }
            }
        }

        binding.etIncomeDate.setOnClickListener {
            showDatePicker { selectedDate ->
                binding.etIncomeDate.setText(selectedDate)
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


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
