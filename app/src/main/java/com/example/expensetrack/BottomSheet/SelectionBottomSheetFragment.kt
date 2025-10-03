package com.imnotndesh.deloitte_demo_app.screen_popups

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.expensetrack.databinding.FragmentSelectionBottomSheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class SelectionBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentSelectionBottomSheetBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: SelectionAdapter

    var title: String = ""
    var hint: String = ""
    var items: List<String> = emptyList()
    var onItemSelected: ((String) -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        _binding = FragmentSelectionBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.formTitle.text = title
        binding.etSearch.hint = hint

        adapter = SelectionAdapter(items) { selected ->
            onItemSelected?.invoke(selected)
            dismiss()
        }

        binding.categoryRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.categoryRecyclerView.adapter = adapter

        // Search filter
        binding.etSearch.addTextChangedListener { query ->
            val filtered = items.filter { it.contains(query.toString(), ignoreCase = true) }
            adapter.updateData(filtered)

            binding.emptyStateView.visibility = if (filtered.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.closeButton.setOnClickListener { dismiss() }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
