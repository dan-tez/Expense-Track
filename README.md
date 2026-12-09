# 💸 Expense Track

**Expense Track** is a clean, offline-first Android application for personal finance management. Built with modern Android architecture (**MVVM**, **Repository pattern**, **Room Database**, and **Jetpack Compose** with **Material Design 3**), it enforces a structured, top-down budgeting workflow: **Income → Budgets → Categories → Expenses**.

---

## ✨ Key Features

* **Structured Financial Hierarchy:** Enforces referential integrity—create an Income source first, allocate it to Budgets, divide Budgets into Categories, and log Expenses against them.
* **Dynamic Real-Time Balances:** Automatically calculates remaining balances across budgets and categories using reactive Kotlin `Flow` streams.
* **Overspending Protection:** Visually highlights overspent categories in red and triggers a confirmation warning dialog before logging expenses that exceed category limits.
* **5-Tab Bottom Navigation:**
  * **Expenses:** Chronological expense feed with search, multi-criteria filtering (budget, category, date), swipe-to-delete with undo, and receipt image previews.
  * **Budgets:** Visual progress cards tracking spent vs. total limits, drilling down into category breakdowns and category-specific expense lists.
  * **Dashboard:** Monthly financial overview featuring total income, expenses, active budgets, spending charts, and budget threshold alerts.
  * **Income:** Dedicated income tracker with detailed views and full CRUD support.
  * **Profile:** Local JSON/DB backup export & import, currency selection, biometric app lock toggle, and Material 3 Light/Dark/System theme switching.
* **100% Offline & Private:** All financial data and receipt URIs are stored locally on-device with zero network dependencies.

---

## 🛠️ Tech Stack & Architecture

* **UI:** Jetpack Compose + Material Design 3
* **Architecture:** MVVM (Model-View-ViewModel) + Repository Pattern
* **Local Persistence:** Room Database (SQLite) with Foreign Keys & TypeConverters
* **Asynchronous & Reactive:** Kotlin Coroutines & StateFlow / Flow
* **Dependency Injection:** Dagger-Hilt
* **Navigation:** Jetpack Navigation Compose
* **Image Loading:** Coil (for receipt previews)

---

## 🗄️ Database Schema

```text
Income (1) ──< Budget (N) ──< BudgetCategory (N) ──< Expense (N)
