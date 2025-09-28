package com.example.expensetrack.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.expensetrack.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)

        setupUI()

        return binding.root
    }

    private fun setupUI() {
        // Example: load sample data into views
        binding.tvName.text = "Sophia Carter"

        binding.imgProfile.setImageResource(com.example.expensetrack.R.drawable.sample_profile)

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
