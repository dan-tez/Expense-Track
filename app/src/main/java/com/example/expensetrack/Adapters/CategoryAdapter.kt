package com.example.expensetrack.ui.category

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.expensetrack.DataClass.BudgetCategoryResponse
import com.example.expensetrack.databinding.ItemCategoryBinding

class CategoryAdapter(
    private var items: List<BudgetCategoryResponse>,
    private val onItemClick: (BudgetCategoryResponse) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    inner class CategoryViewHolder(val binding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: BudgetCategoryResponse) {
            binding.tvCategoryName.text = "Name: ${item.name}"
            binding.tvCategoryDescription.text = "Description: ${ item.description }"
            binding.tvCategoryAmount.text = "AMount: Ksh: ${item.allocatedAmount}"

            binding.root.setOnClickListener {
                onItemClick(item)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun updateList(newList: List<BudgetCategoryResponse>) {
        items = newList
        notifyDataSetChanged()
    }
}
