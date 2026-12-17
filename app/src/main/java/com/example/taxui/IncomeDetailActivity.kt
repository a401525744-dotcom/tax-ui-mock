package com.example.taxui

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.ImageView
import android.widget.NumberPicker
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class IncomeDetailActivity : AppCompatActivity() {

    private var year = 2026
    private var personalTaxSelected = true
    private val typeSelected = mutableMapOf(
        R.id.type_salary to true,
        R.id.type_labor to true,
        R.id.type_author to true,
        R.id.type_royalty to true,
        R.id.type_other to false
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_income_detail)

        findViewById<View>(R.id.detail_back).setOnClickListener { finish() }
        findViewById<View>(R.id.year_row).setOnClickListener { showYearPicker() }

        findViewById<View>(R.id.tax_income_row).setOnClickListener {
            personalTaxSelected = true
            updateTaxSelection()
        }
        findViewById<View>(R.id.tax_vat_row).setOnClickListener {
            personalTaxSelected = false
            updateTaxSelection()
        }

        typeSelected.keys.forEach { id ->
            findViewById<View>(id).setOnClickListener {
                typeSelected[id] = !(typeSelected[id] ?: false)
                updateTypeIcons()
            }
        }

        findViewById<View>(R.id.other_types_toggle).setOnClickListener {
            val extra = findViewById<View>(R.id.extra_types)
            val expanding = extra.visibility == View.GONE
            extra.visibility = if (expanding) View.VISIBLE else View.GONE
            (findViewById<View>(R.id.other_types_toggle) as TextView).text =
                if (expanding) "收起类型 ∧" else "其他类型 ∨"
        }

        findViewById<View>(R.id.query_btn).setOnClickListener {
            startActivity(Intent(this, IncomeResultActivity::class.java))
        }
    }

    private fun updateTaxSelection() {
        findViewById<ImageView>(R.id.tax_income_icon).setImageResource(
            if (personalTaxSelected) R.drawable.ic_check_circle else R.drawable.ic_uncheck_circle
        )
        findViewById<ImageView>(R.id.tax_vat_icon).setImageResource(
            if (personalTaxSelected) R.drawable.ic_uncheck_circle else R.drawable.ic_check_circle
        )
    }

    private fun updateTypeIcons() {
        val iconMap = mapOf(
            R.id.type_salary to R.id.icon_salary,
            R.id.type_labor to R.id.icon_labor,
            R.id.type_author to R.id.icon_author,
            R.id.type_royalty to R.id.icon_royalty,
            R.id.type_other to R.id.icon_other
        )
        typeSelected.forEach { (rowId, checked) ->
            findViewById<ImageView>(iconMap.getValue(rowId)).setImageResource(
                if (checked) R.drawable.ic_check_circle else R.drawable.ic_uncheck_circle
            )
        }
    }

    private fun showYearPicker() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.sheet_year_picker)
        dialog.window?.apply {
            setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.WRAP_CONTENT)
            setGravity(Gravity.BOTTOM)
        }
        val decor = dialog.window!!.decorView
        val picker = decor.findViewById<NumberPicker>(R.id.year_picker)
        picker.minValue = 2022
        picker.maxValue = 2026
        picker.value = year

        decor.findViewById<View>(R.id.picker_cancel).setOnClickListener { dialog.dismiss() }
        decor.findViewById<View>(R.id.picker_confirm).setOnClickListener {
            year = picker.value
            findViewById<TextView>(R.id.year_text).text = year.toString()
            if (year == 2026) {
                findViewById<View>(R.id.tax_section).visibility = View.VISIBLE
                findViewById<TextView>(R.id.type_section_title).text = "请选择个人所得税所得类型"
            } else {
                findViewById<View>(R.id.tax_section).visibility = View.GONE
                findViewById<TextView>(R.id.type_section_title).text = "请选择所得类型"
            }
            dialog.dismiss()
        }
        dialog.show()
    }
}
