package com.example.expensetrack.ui.budget

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetrack.DataClass.BudgetResponse
import com.example.expensetrack.R
import com.example.expensetrack.databinding.ItemBudgetBinding
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class BudgetAdapter(private var items: MutableList<BudgetResponse>,
                    private val onItemClick: (BudgetResponse) -> Unit
) : RecyclerView.Adapter<BudgetAdapter.BudgetViewHolder>() {

    inner class BudgetViewHolder(val binding: ItemBudgetBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BudgetViewHolder {
        val binding = ItemBudgetBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        binding.progressBar.max = 100
        return BudgetViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BudgetViewHolder, position: Int) {
        val item = items[position]
        with(holder.binding) {
            // Budget title and amounts
            textCategory.text = item.name
            textAmount.text = "$${item.spent} / $${item.totalAmount}"
            textLeft.text = "${item.leftPercent}% left"
            imageCategory.setImageResource(R.drawable.ic_food_placeholder)

            holder.itemView.setOnClickListener {
                onItemClick(item) // 👈 trigger click event
            }

            val expenseDateParser = SimpleDateFormat(
                "EEE, dd MMM yyyy HH:mm:ss z",
                Locale.ENGLISH
            )

            val displayDateFormatter = SimpleDateFormat(
                "dd MMMM yyyy",
                Locale.ENGLISH
            )

            val formattedDateRange = try {
                val startExpenseDate = expenseDateParser.parse(item.startDate)
                val endExpenseDate = expenseDateParser.parse(item.endDate)

                if (startExpenseDate != null && endExpenseDate != null) {
                    "${displayDateFormatter.format(startExpenseDate)} - " +
                            displayDateFormatter.format(endExpenseDate)
                } else {
                    "N/A"
                }
            } catch (e: Exception) {
                "N/A"
            }

            textDateRange.text = formattedDateRange

            // ✅ Progress bar handling
            if (item.leftPercent <= 0) {
                progressBar.progress = 100
                val warning = ContextCompat.getColorStateList(root.context, R.color.finance_warning)
                progressBar.progressTintList = warning
                progressBar.progressBackgroundTintList = warning
            } else {
                progressBar.progress = item.usedPercent.coerceIn(0, 100)
                progressBar.progressTintList = ContextCompat.getColorStateList(
                    root.context,
                    R.color.finance_success
                )
                progressBar.progressBackgroundTintList = ContextCompat.getColorStateList(
                    root.context,
                    R.color.finance_text
                )
            }
        }
    }

    override fun getItemCount() = items.size

    fun updateList(newList: List<BudgetResponse>) {
        items = newList as MutableList<BudgetResponse>
        notifyDataSetChanged()
    }
}
