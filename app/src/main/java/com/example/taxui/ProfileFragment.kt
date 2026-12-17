package com.example.taxui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class ProfileFragment : Fragment() {

    private var idVisible = false

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        val idText = view.findViewById<TextView>(R.id.profile_id_text)

        view.findViewById<View>(R.id.profile_eye).setOnClickListener {
            idVisible = !idVisible
            idText.text = if (idVisible) {
                getString(R.string.profile_id)
            } else {
                getString(R.string.profile_id_hidden)
            }
        }

        val toastTargets = listOf(
            R.id.profile_info_btn to "个人信息（纯UI演示）",
            R.id.quick_family to "家庭成员（纯UI演示）",
            R.id.quick_job to "任职受雇（纯UI演示）",
            R.id.quick_bank to "银行卡（纯UI演示）",
            R.id.menu_care to "切换关怀版（纯UI演示）",
            R.id.menu_security to "安全中心（纯UI演示）",
            R.id.menu_help to "帮助中心（纯UI演示）",
            R.id.menu_consult to "我要咨询（纯UI演示）",
            R.id.menu_about to "关于&更新（纯UI演示）",
            R.id.logout_btn to "退出登录（纯UI演示）"
        )
        toastTargets.forEach { (id, message) ->
            view.findViewById<View>(id).setOnClickListener {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }
}
