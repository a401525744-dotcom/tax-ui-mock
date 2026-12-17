package com.example.taxui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DeductionDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_deduction_detail)

        val name = intent.getStringExtra("name") ?: "子女教育"
        val isChildEdu = name == "子女教育"

        findViewById<View>(R.id.ddetail_back).setOnClickListener { finish() }
        findViewById<TextView>(R.id.ddetail_name).text = name
        findViewById<TextView>(R.id.ddetail_name_value).text = name
        findViewById<TextView>(R.id.ddetail_standard).text = if (isChildEdu) "2000.00 元" else "1000.00 元"
        findViewById<TextView>(R.id.ddetail_ratio).text = if (isChildEdu) "父母双方各 50%" else "本人扣除 100%"
        findViewById<TextView>(R.id.ddetail_mine).text = if (isChildEdu) "1000.00 元" else "1000.00 元"

        val rows = if (isChildEdu) {
            listOf(
                "子女姓名" to "刘子涵",
                "证件类型" to "居民身份证",
                "证件号码" to "5106**********0415",
                "出生日期" to "2016-05-18",
                "受教育阶段" to "义务教育（小学）",
                "就读学校" to "成都市实验小学",
                "申报方式" to "通过扣缴义务人申报"
            )
        } else {
            listOf(
                "房屋坐落" to "四川省成都市武侯区",
                "产权证明" to "房屋所有权证",
                "贷款方式" to "商业贷款",
                "贷款银行" to "中国建设银行",
                "首次还款日期" to "2020-08-01",
                "贷款期限" to "240 个月",
                "申报方式" to "通过扣缴义务人申报"
            )
        }

        val box = findViewById<LinearLayout>(R.id.ddetail_info_box)
        val inflater = LayoutInflater.from(this)
        rows.forEachIndexed { index, (label, value) ->
            val row = inflater.inflate(R.layout.item_info_row, box, false)
            row.findViewById<TextView>(R.id.info_label).text = label
            row.findViewById<TextView>(R.id.info_value).text = value
            box.addView(row)
            if (index < rows.size - 1) {
                val divider = View(this)
                divider.layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, 1
                )
                divider.setBackgroundColor(resources.getColor(R.color.divider, theme))
                box.addView(divider)
            }
        }

        findViewById<View>(R.id.ddetail_edit).setOnClickListener {
            Toast.makeText(this, "修改信息（纯UI演示）", Toast.LENGTH_SHORT).show()
        }
        findViewById<View>(R.id.ddetail_delete).setOnClickListener {
            Toast.makeText(this, "删除记录（纯UI演示）", Toast.LENGTH_SHORT).show()
        }
    }
}
