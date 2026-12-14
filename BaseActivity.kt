package com.example.pocketbudget
import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import android.text.InputType
import com.example.pocketbudget.data.BudgetData
abstract class BaseActivity:Activity(){protected lateinit var root:LinearLayout;protected val navy=Color.rgb(24,54,83);protected val teal=Color.rgb(38,156,145);protected val blue=Color.rgb(48,112,153);protected val ink=Color.rgb(35,48,62);protected val categories=listOf("Groceries","Transportation","Bills","Entertainment","Shopping","Other")
 protected fun setup(title:String,layout:Int){setContentView(layout);root=findViewById(R.id.screenRoot);root.removeAllViews();root.addView(text(title,24f,true).apply{setTextColor(navy)})}
 protected fun text(s:String,size:Float=16f,bold:Boolean=false)=TextView(this).apply{text=s;textSize=size;setTextColor(ink);if(bold) setTypeface(null,1);setPadding(4,8,4,8)}
 protected fun field(h:String,numeric:Boolean=false)=EditText(this).apply{hint=h;setSingleLine(true);if(numeric)inputType=InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL}
 protected fun button(s:String,color:Int=blue,act:()->Unit)=Button(this).apply{text=s;setTextColor(Color.WHITE);backgroundTintList=android.content.res.ColorStateList.valueOf(color);setOnClickListener{act()}}
 protected fun card(label:String,value:String,color:Int){val b=LinearLayout(this).apply{orientation=1;setPadding(14,8,14,8);setBackgroundColor(Color.WHITE)};b.addView(text(label,12f));b.addView(text(value,22f,true).apply{setTextColor(color)});root.addView(b);root.addView(text(""))}
 protected fun error(s:String){AlertDialog.Builder(this).setTitle("Check your entry").setMessage(s).setPositiveButton("OK",null).show()}
 protected fun nav(){val bar=LinearLayout(this).apply{orientation=0;gravity=Gravity.CENTER};listOf("Home","History","Budgets","Summary").forEach{n->bar.addView(TextView(this).apply{text=n;gravity=Gravity.CENTER;setTextColor(navy);setPadding(8,14,8,14);setOnClickListener{val c=when(n){"Home"->MainActivity::class.java;"History"->HistoryActivity::class.java;"Budgets"->BudgetsActivity::class.java;else->SummaryActivity::class.java};startActivity(Intent(this@BaseActivity,c));finish()}},LinearLayout.LayoutParams(0,-2,1f))};root.addView(bar)}
}
