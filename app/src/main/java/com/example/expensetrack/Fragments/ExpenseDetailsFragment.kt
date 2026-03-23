package com.example.expensetrack.Fragments

import ExpenseResponse
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.expensetrack.databinding.FragmentExpenseDetailsBinding
import com.example.expensetrack.ui.expense.ExpenseViewModel
import com.example.expensetrack.ui.transactions.RecentExpensesAdapter
import java.text.SimpleDateFormat
import java.util.Locale

class ExpenseDetailsFragment : Fragment() {
    private var _binding: FragmentExpenseDetailsBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: ExpenseViewModel
    private var expenseId: Int = -1
    private lateinit var adapter: RecentExpensesAdapter
    private lateinit var expense: ExpenseResponse


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExpenseDetailsBinding.inflate(inflater, container, false)
        viewModel = ViewModelProvider(this).get(ExpenseViewModel::class.java)

        expenseId = arguments?.getInt("expenseId") ?: -1


        viewModel.fetchExpenseDetails(expenseId) { expenseResponse ->
            if (expenseResponse != null) {
                expense = expenseResponse

                val input = expense.expenseDate

                val formattedDate = try {
                    val parser = SimpleDateFormat(
                        "EEE, dd MMM yyyy HH:mm:ss z",
                        Locale.ENGLISH
                    )
                    val formatter = SimpleDateFormat(
                        "EEEE dd MMMM yyyy",
                        Locale.ENGLISH
                    )
                    formatter.format(parser.parse(input))
                } catch (e: Exception) {
                    "N/A"
                }

                binding.tvExpenseTitle.text = expense.name
                binding.tvExpenseName.text = expense.name
                binding.tvExpenseAmount.text = "₦${expense.amount}"
                binding.tvExpenseDetails.text = expense.details
                binding.tvExpenseDate.text = formattedDate
                binding.tvBudgetId.text = expense.budgetId?.toString() ?: "N/A"
                binding.tvCategoryId.text = expense.categoryId?.toString() ?: "N/A"
            } else {
                binding.tvExpenseTitle.text = "Expense not found"
            }
        }

        /*binding.btnClose.setOnClickListener {
            parentFragmentManager.popBackStack()
        }*/

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


