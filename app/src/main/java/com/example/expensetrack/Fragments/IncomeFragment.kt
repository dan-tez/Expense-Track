package com.example.expensetrack.ui.income

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.DataClass.IncomeItem
import com.example.expensetrack.R
import com.example.expensetrack.databinding.FragmentIncomesBinding

class IncomeFragment : Fragment() {

    private var _binding: FragmentIncomesBinding? = null
    private val binding get() = _binding!!

    private val incomeList = listOf<IncomeItem>(
        IncomeItem(
            name = "Salary",
            source = "Company XYZ",
            amount = 3500.0,
            date = "2025-09-23"
        ),
        IncomeItem(
            name = "Freelance Project",
            source = "Client ABC",
            amount = 1200.0,
            date = "2025-09-20"
        ),
        IncomeItem(
            name = "Dividends",
            source = "Stock Portfolio",
            amount = 200.0,
            date = "2025-09-15"
        ),
        IncomeItem(
            name = "Gift",
            source = "Friend",
            amount = 150.0,
            date = "2025-09-10"
        )
    )



    private lateinit var incomeAdapter: IncomeAdapter // You will create this adapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIncomesBinding.inflate(inflater, container, false)

        setupUI()

        return binding.root
    }

    private fun setupUI() {
        // Setup RecyclerView
        binding.rvIncomes.layoutManager = LinearLayoutManager(requireContext())
        incomeAdapter = IncomeAdapter(incomeList)
        binding.rvIncomes.adapter = incomeAdapter


        binding.textAddIncome.setOnClickListener {

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddIncomeFragment())
                .addToBackStack(null)
                .commit()

        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
