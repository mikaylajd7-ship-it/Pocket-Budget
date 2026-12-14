# Pocket Budget (Android / Kotlin)

Pocket Budget is a manual personal budgeting and expense-tracking app. It uses Kotlin and Android Studio. Local data is stored with SharedPreferences as JSON; it does not connect to bank accounts, use cloud sync, or require financial credentials.

## Activities
- MainActivity: dashboard, monthly income, total expenses, remaining balance, quick actions, recent transactions.
- AddIncomeActivity and AddExpenseActivity: amount, description, category, date, optional note, validation and save.
- HistoryActivity: newest-first history, search, type/category filters, transaction detail dialog.
- BudgetsActivity: category spending against monthly limits and set/update budget dialog.
- SummaryActivity: income, expenses, remaining balance, category totals.

## Open and run
1. Extract this ZIP.
2. Open the `PocketBudget_Kotlin` folder in Android Studio.
3. Allow Gradle sync, select an Android emulator, and press Run.
4. Test income/expense entry, history search/filter, budgets, and summary.

The screenshots supplied with the course materials are design/evidence references. Replace them with native emulator and Android Studio captures if the instructor requires live captures. Create and push the GitHub repository separately, then paste its actual URL into the evidence document.
