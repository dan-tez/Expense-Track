package com.example.expensetrack.ui.income

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetrack.DataClass.IncomeResponse
import com.example.expensetrack.databinding.ItemIncomeBinding
import java.text.SimpleDateFormat
import java.util.Locale

class IncomeAdapter(private var incomes: List<IncomeResponse>) :
    RecyclerView.Adapter<IncomeAdapter.IncomeViewHolder>() {

    inner class IncomeViewHolder(val binding: ItemIncomeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(income: IncomeResponse) {

            val input = income.dateReceived

            val formattedDate = try {
                val parser = SimpleDateFormat(
                    "EEE, dd MMM yyyy HH:mm:ss z",
                    Locale.ENGLISH
                )
                val formatter = SimpleDateFormat(
                    "dd MMMM yyyy",
                    Locale.ENGLISH
                )
                formatter.format(parser.parse(input))
            } catch (e: Exception) {
                "N/A"
            }

            binding.txtIncomeName.text = income.name
            binding.txtIncomeSource.text = income.source
            binding.txtIncomeAmount.text = "$${String.format("%.2f", income.amount)}"
            binding.txtIncomeDate.text = formattedDate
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

    fun updateList(newList: List<IncomeResponse>) {
        incomes = newList
        notifyDataSetChanged()
    }

}
