package com.example.my_task_tracker

import android.os.Bundle
import android.widget.Button // Need this!
import android.widget.Toast  // Need this!
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class addtaskactivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_addtaskactivity)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- OUR NEW CODE STARTS HERE ---

        // 1. Find the Input Box from your XML
        val taskInput = findViewById<EditText>(R.id.editTaskTitle)
        val saveButton = findViewById<Button>(R.id.btnSaveTask)

        saveButton.setOnClickListener {
            val newTask = taskInput.text.toString()

            if (newTask.isNotEmpty()) {
                // 2. Add the text to our Global Notebook
                TaskManager.tasks.add(newTask)

                Toast.makeText(this, "Task Saved!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Please enter a task", Toast.LENGTH_SHORT).show()
            }
        }
    }
}