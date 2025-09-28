package com.example.expensetrack.ui.income

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetrack.DataClass.IncomeItem
import com.example.expensetrack.databinding.ItemIncomeBinding

class IncomeAdapter(private var incomes: List<IncomeItem>) :
    RecyclerView.Adapter<IncomeAdapter.IncomeViewHolder>() {

    inner class IncomeViewHolder(val binding: ItemIncomeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(income: IncomeItem) {
            binding.txtIncomeName.text = income.name
            binding.txtIncomeSource.text = income.source
            binding.txtIncomeAmount.text = "$${String.format("%.2f", income.amount)}"
            binding.txtIncomeDate.text = income.date
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IncomeViewHolder {
        val binding = ItemIncomeBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return IncomeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: IncomeViewHolder, position: Int) {
        holder.bind(incomes[position])
    }

    override fun getItemCount(): Int = incomes.size

    // Optional: Update list dynamically
    fun updateData(newIncomes: List<IncomeItem>) {
        incomes = newIncomes
        notifyDataSetChanged()
    }
}
