package com.example.taxui

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AnnualActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_annual)

        findViewById<View>(R.id.annual_back).setOnClickListener { finish() }
        findViewById<View>(R.id.annual_deduction_row).setOnClickListener {
            startActivity(Intent(this, DeductionActivity::class.java))
        }
        findViewById<View>(R.id.annual_detail_more).setOnClickListener {
            startActivity(Intent(this, IncomeDetailActivity::class.java))
        }
    }
}
