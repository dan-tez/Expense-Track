package com.example.expensetrack.ui.transactions

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetrack.DataClass.TransactionItem
import com.example.expensetrack.databinding.ItemExpenseBinding

class RecentExpensesAdapter(
    private var items: List<TransactionItem>,
    private val onItemClicked: ((TransactionItem) -> Unit)? = null
) : RecyclerView.Adapter<RecentExpensesAdapter.TransactionViewHolder>() {

    inner class TransactionViewHolder(private val binding: ItemExpenseBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: TransactionItem) {
            binding.txtTitle.text = item.name
            binding.txtSubtitle.text = item.category
            binding.txtDate.text = item.date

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

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val binding = ItemExpenseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TransactionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<TransactionItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
