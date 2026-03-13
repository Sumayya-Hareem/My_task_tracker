package com.example.my_task_tracker

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ViewTasksActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_tasks)

        val tvTaskList = findViewById<TextView>(R.id.tvTaskList)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // 1. Get all tasks from the Notebook and join them with new lines
        if (TaskManager.tasks.isNotEmpty()) {
            val allTasks = TaskManager.tasks.joinToString(separator = "\n") { "- $it" }
            tvTaskList.text = allTasks
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}