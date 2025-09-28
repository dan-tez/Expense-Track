package com.example.expensetrack.ui.budget

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.DataClass.BudgetItem
import com.example.expensetrack.R
import com.example.expensetrack.databinding.FragmentBudgetBinding

class BudgetFragment : Fragment() {

    private var _binding: FragmentBudgetBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: BudgetAdapter

    // Sample data
    private val allItems = listOf(
        BudgetItem("Food & Drink", spent = 250, limit = 500, leftPercent = 50, iconRes = R.drawable.ic_food_placeholder, period = "Daily"),
        BudgetItem("Transport", spent = 10, limit = 30, leftPercent = 66, iconRes = R.drawable.ic_food_placeholder, period = "Daily"),
        BudgetItem("Groceries", spent = 80, limit = 150, leftPercent = 47, iconRes = R.drawable.ic_food_placeholder, period = "Weekly"),
        BudgetItem("Entertainment", spent = 50, limit = 200, leftPercent = 75, iconRes = R.drawable.ic_food_placeholder, period = "Weekly"),
        BudgetItem("Rent", spent = 1200, limit = 1200, leftPercent = 0, iconRes = R.drawable.ic_food_placeholder, period = "Monthly"),
        BudgetItem("Utilities", spent = 200, limit = 400, leftPercent = 50, iconRes = R.drawable.ic_food_placeholder, period = "Monthly")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBudgetBinding.inflate(inflater, container, false)

        setupRecyclerView()

        binding.textAddBudget.setOnClickListener {
            Toast.makeText(requireContext(), "Add Budget clicked!", Toast.LENGTH_SHORT).show()

            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, AddBudgetFragment())
                .addToBackStack(null)
                .commit()
        }

        return binding.root
    }

    private fun setupRecyclerView() {
        adapter = BudgetAdapter(allItems)
        binding.recyclerViewBudgets.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerViewBudgets.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
