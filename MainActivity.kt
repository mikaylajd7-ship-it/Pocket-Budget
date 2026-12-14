package com.example.pocketbudget
import android.content.Intent
import android.os.Bundle
import android.widget.*
import com.example.pocketbudget.data.BudgetData
class MainActivity:BaseActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);render()};override fun onResume(){super.onResume();render()}
 private fun render(){setup("Pocket Budget",R.layout.activity_main);root.addView(text("November overview",20f));card("MONTHLY INCOME",BudgetData.money(BudgetData.income(this)),0xFF307099.toInt());card("TOTAL EXPENSES",BudgetData.money(BudgetData.expenses(this)),0xFFB45151.toInt());card("REMAINING BALANCE",BudgetData.money(BudgetData.income(this)-BudgetData.expenses(this)),0xFF269C91.toInt());root.addView(text("Quick actions",18f));root.addView(button("＋ Add Income",0xFF269C91.toInt()){startActivity(Intent(this,AddIncomeActivity::class.java))});root.addView(button("＋ Add Expense",blue){startActivity(Intent(this,AddExpenseActivity::class.java))});root.addView(text("Recent transactions",18f));BudgetData.all(this).sortedByDescending{it.date}.take(5).forEach{root.addView(text("${it.description}   ${if(it.type=="INCOME")"+" else "-"}${BudgetData.money(it.amount)}"))};nav()}}
