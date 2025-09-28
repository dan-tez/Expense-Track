package com.example.expensetrack.ui.budget

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetrack.DataClass.BudgetItem
import com.example.expensetrack.R
import com.example.expensetrack.databinding.ItemBudgetBinding

class BudgetAdapter(private var items: List<BudgetItem>) :
    RecyclerView.Adapter<BudgetAdapter.BudgetViewHolder>() {

    inner class BudgetViewHolder(val binding: ItemBudgetBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BudgetViewHolder {
        val binding = ItemBudgetBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        // Ensure max is set once (optional)
        binding.progressBar.max = 100
        return BudgetViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BudgetViewHolder, position: Int) {
        val item = items[position]
        with(holder.binding) {
            textCategory.text = item.category
            textAmount.text = "$${item.spent} / $${item.limit}"
            textLeft.text = "${item.leftPercent}% left"
            imageCategory.setImageResource(item.iconRes)

            // clamp left percent
            val left = item.leftPercent.coerceIn(0, 100)
            val used = 100 - left

            if (left == 0) {
                // Fully used -> whole bar is warning color
                progressBar.progress = 100
                val warning = ContextCompat.getColorStateList(root.context, R.color.finance_warning)
                progressBar.progressTintList = warning
                // tint the background track also to warning so whole bar appears warning
                progressBar.progressBackgroundTintList = warning
            } else {
                // Used portion is 'finance_success', remaining track is 'finance_accent'
                progressBar.progress = used
                progressBar.progressTintList = ContextCompat.getColorStateList(root.context, R.color.finance_success)
                progressBar.progressBackgroundTintList = ContextCompat.getColorStateList(root.context, R.color.finance_text)
            }
        }
    }

    override fun getItemCount() = items.size

    fun updateData(newItems: List<BudgetItem>) {
        items = newItems
        notifyDataSetChanged()
    }
}
