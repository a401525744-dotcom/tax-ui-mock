package com.example.taxui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        view.findViewById<View>(R.id.service_income).setOnClickListener {
            startActivity(Intent(requireContext(), IncomeDetailActivity::class.java))
        }
        view.findViewById<View>(R.id.service_annual).setOnClickListener {
            startActivity(Intent(requireContext(), AnnualActivity::class.java))
        }
        view.findViewById<View>(R.id.home_record_btn).setOnClickListener {
            startActivity(Intent(requireContext(), AnnualActivity::class.java))
        }
        view.findViewById<View>(R.id.deduction_fill).setOnClickListener {
            startActivity(Intent(requireContext(), DeductionActivity::class.java))
        }
        view.findViewById<View>(R.id.deduction_query).setOnClickListener {
            startActivity(Intent(requireContext(), DeductionActivity::class.java))
        }

        val placeholders = listOf(
            R.id.home_search to "搜索功能（纯UI演示）",
            R.id.home_scan to "扫一扫（纯UI演示）",
            R.id.home_notice to "公告详情（纯UI演示）",
            R.id.service_record to "纳税记录开具（纯UI演示）",
            R.id.service_pension to "个人养老金扣除管理（纯UI演示）"
        )
        placeholders.forEach { (id, message) ->
            view.findViewById<View>(id).setOnClickListener {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }
}
