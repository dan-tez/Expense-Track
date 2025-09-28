package com.example.expensetrack.ui.transactions

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetrack.DataClass.TransactionItem
import com.example.expensetrack.databinding.ItemExpenseBinding

class RecentExpensesAdapter(
    private var items: List<TransactionItem>
) : RecyclerView.Adapter<RecentExpensesAdapter.TransactionViewHolder>() {

    inner class TransactionViewHolder(private val binding: ItemExpenseBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(item: TransactionItem) {
            binding.txtTitle.text = item.title
            binding.txtSubtitle.text = item.subtitle
            binding.txtAmount.text = item.amount

            // Set color depending on income or expense
            val context = binding.root.context
            val colorRes = if (item.isExpense) android.R.color.holo_red_light else android.R.color.holo_green_dark
            binding.txtAmount.setTextColor(context.getColor(colorRes))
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
