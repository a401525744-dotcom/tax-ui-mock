package com.example.taxui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class IncomeResultActivity : AppCompatActivity() {

    private data class Record(
        val type: String,
        val month: String,
        val subtype: String,
        val payer: String,
        val income: String,
        val tax: String
    )

    private val records = listOf(
        Record("工资薪金", "2025-12", "正常工资薪金", "中国人寿保险股份有...", "10611.48元", "0.00元"),
        Record("工资薪金", "2025-11", "正常工资薪金", "中国人寿保险股份有...", "12764.53元", "0.00元"),
        Record("工资薪金", "2025-10", "正常工资薪金", "中国人寿保险股份有...", "12018.47元", "0.00元"),
        Record("工资薪金", "2025-09", "正常工资薪金", "中国人寿保险股份有...", "11011.48元", "0.00元"),
        Record("工资薪金", "2025-08", "正常工资薪金", "中国人寿保险股份有...", "10864.53元", "0.00元"),
        Record("工资薪金", "2025-07", "正常工资薪金", "中国人寿保险股份有...", "11218.47元", "0.00元"),
        Record("工资薪金", "2025-06", "正常工资薪金", "中国人寿保险股份有...", "11911.48元", "0.00元"),
        Record("工资薪金", "2025-05", "正常工资薪金", "中国人寿保险股份有...", "10664.53元", "0.00元"),
        Record("工资薪金", "2025-04", "正常工资薪金", "中国人寿保险股份有...", "12118.47元", "0.00元"),
        Record("工资薪金", "2025-03", "正常工资薪金", "中国人寿保险股份有...", "10911.48元", "0.00元"),
        Record("工资薪金", "2025-02", "正常工资薪金", "中国人寿保险股份有...", "12664.53元", "0.00元"),
        Record("工资薪金", "2025-01", "正常工资薪金", "中国人寿保险股份有...", "11818.47元", "0.00元")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_income_result)

        findViewById<View>(R.id.result_back).setOnClickListener { finish() }
        findViewById<View>(R.id.batch_appeal).setOnClickListener {
            Toast.makeText(this, "批量申诉（纯UI演示）", Toast.LENGTH_SHORT).show()
        }

        val container = findViewById<LinearLayout>(R.id.record_container)
        records.forEachIndexed { index, record ->
            val item = LayoutInflater.from(this)
                .inflate(R.layout.item_income_record, container, false)
            item.findViewById<TextView>(R.id.item_type).text = record.type
            item.findViewById<TextView>(R.id.item_month).text = record.month
            item.findViewById<TextView>(R.id.item_subtype).text = "所得项目小类：${record.subtype}"
            item.findViewById<TextView>(R.id.item_payer).text = "扣缴义务人：${record.payer}"
            item.findViewById<TextView>(R.id.item_income).text = "收入：${record.income}"
            item.findViewById<TextView>(R.id.item_tax).text = "已申报税额：${record.tax}"
            item.setOnClickListener {
                Toast.makeText(this, "${record.month} 明细（纯UI演示）", Toast.LENGTH_SHORT).show()
            }
            container.addView(item)

            if (index != records.lastIndex) {
                val gap = View(this).apply {
                    layoutParams = LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        resources.getDimensionPixelSize(R.dimen.record_gap)
                    )
                    setBackgroundColor(resources.getColor(R.color.page_bg, theme))
                }
                container.addView(gap)
            }
        }
    }
}
