package com.example.expensetrack.ui.income

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.expensetrack.databinding.FragmentAddIncomeBinding

class AddIncomeFragment : Fragment() {

    private var _binding: FragmentAddIncomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddIncomeBinding.inflate(inflater, container, false)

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
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Here you can handle adding income to your database or list
            Toast.makeText(requireContext(), "Income added: $name - $amount", Toast.LENGTH_SHORT).show()

            // Optionally clear fields
            binding.etIncomeName.text?.clear()
            binding.etIncomeSource.text?.clear()
            binding.etIncomeAmount.text?.clear()
            binding.etIncomeDate.text?.clear()
        }

        // Optionally, setup a date picker for the date field
        binding.etIncomeDate.setOnClickListener {
            // TODO: Implement date picker dialog
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
