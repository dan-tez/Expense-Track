package com.example.expensetrack.Activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.commit
import com.example.expensetrack.LoginActivity
import com.example.expensetrack.R
import com.example.expensetrack.databinding.ActivityMainBinding
import com.example.expensetrack.ui.budget.BudgetFragment
import com.example.expensetrack.ui.dashboard.DashboardFragment
import com.example.expensetrack.ui.income.IncomeFragment
import com.example.expensetrack.ui.profile.ProfileFragment
import com.example.expensetrack.ui.transactions.RecentExpensesFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Check if user is logged in
        val prefs = getSharedPreferences("user_session", MODE_PRIVATE)
        val isLoggedIn = prefs.getBoolean("is_logged_in", false)

        if (!isLoggedIn) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Enable edge-to-edge UI
        WindowCompat.setDecorFitsSystemWindows(window, false)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(view.paddingLeft, systemBars.top, view.paddingRight, systemBars.bottom)
            insets
        }

        // Load default fragment
        if (savedInstanceState == null) {
            supportFragmentManager.commit {
                replace(R.id.fragment_container, DashboardFragment())
            }
            // Clear selection (center FAB represents dashboard)
            binding.bottomNavigationView.menu.setGroupCheckable(0, false, true)
        }

        // Bottom navigation listener
        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            binding.bottomNavigationView.menu.setGroupCheckable(0, true, true)

            when (item.itemId) {
                R.id.nav_expenses -> {
                    supportFragmentManager.commit {
                        replace(binding.fragmentContainer.id, RecentExpensesFragment())
                    }
                    true
                }

                R.id.nav_budget -> {
                    supportFragmentManager.commit {
                        replace(binding.fragmentContainer.id, BudgetFragment())
                    }
                    true
                }

                R.id.nav_income -> {
                    supportFragmentManager.commit {
                        replace(binding.fragmentContainer.id, IncomeFragment())
                    }
                    true
                }

                R.id.nav_profile -> {
                    supportFragmentManager.commit {
                        replace(binding.fragmentContainer.id, ProfileFragment())
                    }
                    true
                }

                else -> false
            }
        }

        // Floating Action Button (Dashboard)
        binding.fabCenter.setOnClickListener {
            supportFragmentManager.commit {
                replace(binding.fragmentContainer.id, DashboardFragment())
            }
            binding.bottomNavigationView.menu.setGroupCheckable(0, false, true)
        }
    }
}
