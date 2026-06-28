package com.piyushnanwani.todoapp

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {


    private var newTask: EditText? = null
    private var submitButton: Button? = null
    private var taskListTV: TextView? = null

    private var taskList: String? = null // Variable to hold the task list

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

       newTask = findViewById(R.id.editTextText)
        submitButton = findViewById(R.id.button)
        taskListTV = findViewById(R.id.taskListTextView)


        submitButton?.setOnClickListener {
            val task = newTask?.text.toString()
            if (task.isNotEmpty()) {
                Log.d("MainActivity", "New task submitted: $task")
                // Handle the new task (e.g., add it to a list or database)
                newTask?.text?.clear() // Clear the input field after submission

                taskList = if (taskList.isNullOrEmpty()) {
                    task
                } else {
                    "$taskList\n$task"
                }

                taskListTV?.text = taskList // Update the TextView with the new task list
            }
        }

    }
}