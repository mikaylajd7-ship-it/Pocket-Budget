package com.example.pocketbudget.data
import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class Transaction(val id:Long,val type:String,val amount:Double,val description:String,val category:String,val date:String,val note:String)
object BudgetData {
 private const val PREFS="pocket_budget_data"; private const val TX="transactions"; private const val BUDGETS="budgets"
 private fun prefs(c:Context)=c.getSharedPreferences(PREFS,Context.MODE_PRIVATE)
 fun all(c:Context):MutableList<Transaction>{ val a=JSONArray(prefs(c).getString(TX,"[]")); val out=mutableListOf<Transaction>(); for(i in 0 until a.length()){val o=a.getJSONObject(i);out.add(Transaction(o.getLong("id"),o.getString("type"),o.getDouble("amount"),o.getString("description"),o.getString("category"),o.getString("date"),o.optString("note")))}; if(out.isEmpty()){out.add(Transaction(1,"INCOME",1200.0,"Paycheck","Paycheck","2026-11-03","November pay"));out.add(Transaction(2,"EXPENSE",85.2,"Groceries","Groceries","2026-11-03","Weekly shopping"));out.add(Transaction(3,"EXPENSE",42.0,"Gas","Transportation","2026-11-29",""));out.add(Transaction(4,"EXPENSE",90.4,"Electric bill","Bills","2026-11-26","")); saveAll(c,out)}; return out }
 private fun saveAll(c:Context,list:List<Transaction>){val a=JSONArray();list.forEach{x->a.put(JSONObject().put("id",x.id).put("type",x.type).put("amount",x.amount).put("description",x.description).put("category",x.category).put("date",x.date).put("note",x.note))};prefs(c).edit().putString(TX,a.toString()).apply()}
 fun save(c:Context,t:Transaction){val l=all(c);l.add(t);saveAll(c,l)}
 fun budgets(c:Context):MutableMap<String,Double>{val o=JSONObject(prefs(c).getString(BUDGETS,"{}"));val m=mutableMapOf<String,Double>();o.keys().forEach{m[it]=o.getDouble(it)};if(m.isEmpty()){m["Groceries"]=400.0;m["Transportation"]=200.0;m["Bills"]=500.0;m["Entertainment"]=100.0;m["Shopping"]=150.0};return m}
 fun setBudget(c:Context,cat:String,v:Double){val m=budgets(c);m[cat]=v;val o=JSONObject();m.forEach{(k,x)->o.put(k,x)};prefs(c).edit().putString(BUDGETS,o.toString()).apply()}
 fun income(c:Context)=all(c).filter{it.type=="INCOME"}.sumOf{it.amount};fun expenses(c:Context)=all(c).filter{it.type=="EXPENSE"}.sumOf{it.amount}
 fun money(v:Double)=String.format(Locale.US,"$%,.2f",v);fun today()=SimpleDateFormat("yyyy-MM-dd",Locale.US).format(Date())
}
