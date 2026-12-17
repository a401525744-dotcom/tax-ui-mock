package com.example.taxui

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DeductionActivity : AppCompatActivity() {

    private var year = 2025

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_deduction)

        findViewById<View>(R.id.deduction_back).setOnClickListener { finish() }

        findViewById<View>(R.id.deduction_year_row).setOnClickListener { showYearPicker() }

        findViewById<View>(R.id.item_child_edu).setOnClickListener {
            openDetail("子女教育")
        }
        findViewById<View>(R.id.item_housing_loan).setOnClickListener {
            openDetail("住房贷款利息")
        }

        val toastIds = listOf(
            R.id.type_continue_edu, R.id.type_medical, R.id.type_rent,
            R.id.type_elderly, R.id.type_infant, R.id.type_other_deduction
        )
        toastIds.forEach { id ->
            findViewById<View>(id).setOnClickListener {
                Toast.makeText(this, "填报入口（纯UI演示）", Toast.LENGTH_SHORT).show()
            }
        }

        findViewById<View>(R.id.deduction_add_btn).setOnClickListener {
            Toast.makeText(this, "新增扣除（纯UI演示）", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openDetail(name: String) {
        val intent = Intent(this, DeductionDetailActivity::class.java)
        intent.putExtra("name", name)
        startActivity(intent)
    }

    private fun showYearPicker() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.sheet_year_picker)
        dialog.window?.apply {
            setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT)
            setGravity(Gravity.BOTTOM)
        }
        val picker = dialog.findViewById<NumberPicker>(R.id.year_picker)
        picker.minValue = 2022
        picker.maxValue = 2026
        picker.value = year
        dialog.findViewById<View>(R.id.picker_cancel).setOnClickListener { dialog.dismiss() }
        dialog.findViewById<View>(R.id.picker_confirm).setOnClickListener {
            year = picker.value
            findViewById<TextView>(R.id.deduction_year_row).text = "扣除年度：$year ›"
            dialog.dismiss()
        }
        dialog.show()
    }
}
