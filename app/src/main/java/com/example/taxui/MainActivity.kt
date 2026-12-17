package com.example.taxui

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private data class Tab(val container: Int, val icon: Int, val text: Int, val label: String)

    private val tabs = listOf(
        Tab(R.id.nav_home, R.id.nav_home_icon, R.id.nav_home_text, "首页"),
        Tab(R.id.nav_todo, R.id.nav_todo_icon, R.id.nav_todo_text, "待办"),
        Tab(R.id.nav_handle, R.id.nav_handle_icon, R.id.nav_handle_text, "办&查"),
        Tab(R.id.nav_msg, R.id.nav_msg_icon, R.id.nav_msg_text, "消息"),
        Tab(R.id.nav_me, R.id.nav_me_icon, R.id.nav_me_text, "我的")
    )

    private var selectedTab = R.id.nav_me

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        tabs.forEach { tab ->
            findViewById<View>(tab.container).setOnClickListener { switchTab(tab.container) }
        }
        switchTab(R.id.nav_me)
    }

    private fun switchTab(id: Int) {
        selectedTab = id
        tabs.forEach { tab ->
            val active = tab.container == id
            findViewById<ImageView>(tab.icon).setColorFilter(
                if (active) Color.parseColor("#2F6BFF") else Color.parseColor("#98A1B2")
            )
            findViewById<TextView>(tab.text).setTextColor(
                if (active) Color.parseColor("#2F6BFF") else Color.parseColor("#98A1B2")
            )
        }
        val fragment = when (id) {
            R.id.nav_home -> HomeFragment()
            R.id.nav_me -> ProfileFragment()
            else -> PlaceholderFragment.newInstance(
                tabs.first { it.container == id }.label + "（页面占位）"
            )
        }
        supportFragmentManager.beginTransaction()
            .replace(R.id.main_content, fragment)
            .commit()
    }
}
