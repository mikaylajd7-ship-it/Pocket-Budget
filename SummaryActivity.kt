package com.example.pocketbudget
import android.os.Bundle
import com.example.pocketbudget.data.BudgetData
class SummaryActivity:BaseActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setup("Spending Summary",R.layout.activity_summary);val i=BudgetData.income(this);val e=BudgetData.expenses(this);card("TOTAL INCOME",BudgetData.money(i),teal);card("TOTAL EXPENSES",BudgetData.money(e),0xFFB45151.toInt());card("REMAINING BALANCE",BudgetData.money(i-e),navy);root.addView(text("Spending by category",18f));categories.forEach{c->val v=BudgetData.all(this).filter{it.type=="EXPENSE"&&it.category==c}.sumOf{it.amount};if(v>0)card(c,BudgetData.money(v),blue)};nav()}}
