package com.example.expensetrack.ui.transactions

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.DataClass.TransactionItem
import com.example.expensetrack.R
import com.example.expensetrack.databinding.FragmentRececentExpensesBinding
import com.example.expensetrack.ui.expense.AddExpenseFragment

class RecentExpensesFragment : Fragment() {

    private var _binding: FragmentRececentExpensesBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: RecentExpensesAdapter

    private val allTransactions = listOf(
        TransactionItem("Fresh Foods Market", "Groceries", "-$45.20", true, R.drawable.ic_shopping_cart),
        TransactionItem("Uber Ride", "Transport", "-$12.50", true, R.drawable.ic_shopping_cart),
        TransactionItem("Salary", "Income", "+$2,500", false, R.drawable.ic_shopping_cart),
        TransactionItem("Netflix", "Entertainment", "-$15.99", true, R.drawable.ic_shopping_cart),
        TransactionItem("Electricity Bill", "Utilities", "-$120.00", true, R.drawable.ic_shopping_cart)
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRececentExpensesBinding.inflate(inflater, container, false)

        setupRecyclerView()
        setupSearch()

        binding.textAddExpense.setOnClickListener {
            // Handle add expense click
            Toast.makeText(requireContext(), "Add Expense clicked!", Toast.LENGTH_SHORT).show()

            // Example: navigate to AddExpenseFragment
             parentFragmentManager.beginTransaction()
                 .replace(R.id.fragment_container, AddExpenseFragment())
               .addToBackStack(null)
                .commit()
        }


        return binding.root
    }

    private fun setupRecyclerView() {
        adapter = RecentExpensesAdapter(allTransactions)
        binding.rvTransactions.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTransactions.adapter = adapter
    }

    private fun setupSearch() {
        binding.inputSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val query = s.toString().lowercase()
                val filtered = allTransactions.filter {
                    it.title.lowercase().contains(query) || it.subtitle.lowercase().contains(query)
                }
                adapter.updateData(filtered)
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
