package com.example.expensetrack.ui.transactions

import ExpenseResponse
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetrack.databinding.ItemExpenseBinding
import java.text.SimpleDateFormat
import java.util.Locale

class RecentExpensesAdapter(
    private var items: List<ExpenseResponse>,
    private val onItemClicked: ((ExpenseResponse) -> Unit)? = null
) : RecyclerView.Adapter<RecentExpensesAdapter.ExpenseViewHolder>() {

    inner class ExpenseViewHolder(private val binding: ItemExpenseBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: ExpenseResponse) {
            val input = item.expenseDate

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

            binding.txtDate.text = formattedDate
            binding.txtTitle.text = item.name
            binding.txtSubtitle.text = item.categoryId.toString()



            // Format amount
            val amountText = if (item.amount < 0) {
                "-$${String.format("%.2f", -item.amount)}"
            } else {
                "+$${String.format("%.2f", item.amount)}"
            }
            binding.txtAmount.text = amountText

            // Set color based on income/expense
            val context = binding.root.context
            val colorRes = if (item.amount < 0) {
                android.R.color.holo_red_light
            } else {
                android.R.color.holo_green_dark
            }
            binding.txtAmount.setTextColor(ContextCompat.getColor(context, colorRes))

            // Handle clicks → show details
            binding.root.setOnClickListener {
                onItemClicked?.invoke(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExpenseViewHolder {
        val binding = ItemExpenseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ExpenseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExpenseViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<ExpenseResponse>) {
        items = newItems
        notifyDataSetChanged()
    }
}
